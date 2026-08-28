import React, { createContext, useContext, useState, useEffect } from 'react';
import { notificationApi } from '../api/notificationApi';
import { useAuth } from './AuthContext';

const NotificationContext = createContext(null);

export const NotificationProvider = ({ children }) => {
  const { user } = useAuth();
  const [notifications, setNotifications] = useState([]);
  const [unreadCount, setUnreadCount] = useState(0);
  const [pushEnabled, setPushEnabled] = useState(false);
  const [settings, setSettings] = useState(null);

  // Load notification settings and unread items when user logs in
  useEffect(() => {
    if (user) {
      loadSettings();
      loadNotifications();
      checkBrowserPushPermission();
    }
  }, [user]);

  const loadSettings = async () => {
    try {
      const data = await notificationApi.getSettings();
      setSettings(data);
    } catch (err) {
      console.error('Failed to load notification settings:', err);
    }
  };

  const loadNotifications = async () => {
    try {
      const [list, countRes] = await Promise.all([
        notificationApi.getNotifications(),
        notificationApi.getUnreadCount(),
      ]);
      setNotifications(list);
      setUnreadCount(countRes.unreadCount || 0);
    } catch (err) {
      console.error('Failed to load notifications:', err);
    }
  };

  const checkBrowserPushPermission = () => {
    if ('Notification' in window) {
      setPushEnabled(Notification.permission === 'granted');
    }
  };

  const requestPushPermission = async () => {
    if (!('Notification' in window)) {
      alert('This browser does not support desktop push notifications.');
      return false;
    }

    try {
      const permission = await Notification.requestPermission();
      const granted = permission === 'granted';
      setPushEnabled(granted);

      if (granted) {
        showBrowserNotification(
          'Daily Check-in Reminders Active',
          'Serene will gently remind you for your daily mental wellness companion check-ins.'
        );
      }
      return granted;
    } catch (err) {
      console.error('Error requesting push permission:', err);
      return false;
    }
  };

  const showBrowserNotification = (title, body, icon) => {
    if ('Notification' in window && Notification.permission === 'granted') {
      new Notification(title, {
        body: body || 'Time for your daily mental wellness pause.',
        icon: icon || '/favicon.ico',
      });
    }
  };

  const markAsRead = async (id) => {
    try {
      await notificationApi.markAsRead(id);
      setNotifications((prev) =>
        prev.map((n) => (n.id === id ? { ...n, isRead: true } : n))
      );
      setUnreadCount((prev) => Math.max(0, prev - 1));
    } catch (err) {
      console.error('Failed to mark notification as read:', err);
    }
  };

  const markAllAsRead = async () => {
    try {
      await notificationApi.markAllAsRead();
      setNotifications((prev) => prev.map((n) => ({ ...n, isRead: true })));
      setUnreadCount(0);
    } catch (err) {
      console.error('Failed to mark all as read:', err);
    }
  };

  return (
    <NotificationContext.Provider
      value={{
        notifications,
        unreadCount,
        pushEnabled,
        settings,
        requestPushPermission,
        showBrowserNotification,
        markAsRead,
        markAllAsRead,
        refreshNotifications: loadNotifications,
      }}
    >
      {children}
    </NotificationContext.Provider>
  );
};

export const useNotifications = () => {
  const context = useContext(NotificationContext);
  if (!context) {
    throw new Error('useNotifications must be used within a NotificationProvider');
  }
  return context;
};
