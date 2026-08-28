import React from 'react';
import { useNotifications } from '../context/NotificationContext';
import { Bell, Check, CheckCheck, Sparkles, Flame, AlertTriangle, MessageSquareHeart } from 'lucide-react';

export default function NotificationCenter({ onClose }) {
  const { notifications, unreadCount, markAsRead, markAllAsRead, pushEnabled, requestPushPermission } = useNotifications();

  const getIcon = (type) => {
    switch (type) {
      case 'STREAK':
        return <Flame className="w-4 h-4 text-amber-500" />;
      case 'AFFIRMATION':
        return <Sparkles className="w-4 h-4 text-purple-500" />;
      case 'HIGH_STRESS_ALERT':
        return <AlertTriangle className="w-4 h-4 text-rose-500" />;
      default:
        return <MessageSquareHeart className="w-4 h-4 text-teal-500" />;
    }
  };

  return (
    <div className="absolute right-0 mt-3 w-80 sm:w-96 bg-white rounded-3xl shadow-2xl border border-slate-200/90 z-50 overflow-hidden animate-in fade-in slide-in-from-top-2 duration-200">
      {/* Header */}
      <div className="p-4 bg-slate-50/80 border-b border-slate-100 flex items-center justify-between">
        <div className="flex items-center space-x-2">
          <Bell className="w-4 h-4 text-slate-700" />
          <h4 className="text-xs font-bold text-slate-800">Notifications & Daily Check-ins</h4>
          {unreadCount > 0 && (
            <span className="px-1.5 py-0.2 rounded-full text-[10px] font-bold bg-rose-500 text-white">
              {unreadCount} new
            </span>
          )}
        </div>
        {unreadCount > 0 && (
          <button
            onClick={markAllAsRead}
            className="text-[11px] font-semibold text-teal-700 hover:text-teal-900 flex items-center space-x-1"
          >
            <CheckCheck className="w-3.5 h-3.5" />
            <span>Mark all read</span>
          </button>
        )}
      </div>

      {/* Browser Push Permission Banner */}
      {!pushEnabled && (
        <div className="p-3 bg-gradient-to-r from-teal-50 to-indigo-50 border-b border-teal-100 flex items-center justify-between text-xs">
          <div>
            <span className="font-bold text-slate-800 block text-[11px]">Enable Browser Push</span>
            <span className="text-[10px] text-slate-500">Get gentle daily check-in reminders</span>
          </div>
          <button
            onClick={requestPushPermission}
            className="px-2.5 py-1 bg-teal-600 hover:bg-teal-700 text-white rounded-lg font-bold text-[10px] shadow-xs"
          >
            Allow
          </button>
        </div>
      )}

      {/* Notifications List */}
      <div className="max-h-80 overflow-y-auto divide-y divide-slate-100">
        {notifications.length === 0 ? (
          <div className="p-8 text-center text-slate-400">
            <Bell className="w-8 h-8 mx-auto mb-2 opacity-30" />
            <p className="text-xs font-medium">All caught up! No notifications.</p>
          </div>
        ) : (
          notifications.map((notif) => (
            <div
              key={notif.id}
              onClick={() => markAsRead(notif.id)}
              className={`p-3.5 hover:bg-slate-50 cursor-pointer transition-colors flex items-start space-x-3 ${
                !notif.isRead ? 'bg-teal-50/20' : ''
              }`}
            >
              <div className="p-2 rounded-xl bg-slate-100 mt-0.5">{getIcon(notif.type)}</div>
              <div className="flex-1 min-w-0">
                <div className="flex items-center justify-between mb-0.5">
                  <span className="text-xs font-bold text-slate-800 truncate">{notif.title}</span>
                  {!notif.isRead && (
                    <span className="w-2 h-2 rounded-full bg-teal-500 flex-shrink-0"></span>
                  )}
                </div>
                <p className="text-[11px] text-slate-600 leading-snug">{notif.message}</p>
                <span className="text-[9px] text-slate-400 mt-1 block">
                  {new Date(notif.createdAt).toLocaleDateString()} at{' '}
                  {new Date(notif.createdAt).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })}
                </span>
              </div>
            </div>
          ))
        )}
      </div>

      {/* Footer */}
      <div className="p-2.5 bg-slate-50 border-t border-slate-100 text-center">
        <button
          onClick={onClose}
          className="text-xs font-semibold text-slate-600 hover:text-slate-900"
        >
          Close Drawer
        </button>
      </div>
    </div>
  );
}
