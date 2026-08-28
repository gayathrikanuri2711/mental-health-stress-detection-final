import React, { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import { useNotifications } from '../context/NotificationContext';
import { notificationApi } from '../api/notificationApi';
import { authApi } from '../api/authApi';
import {
  Settings as SettingsIcon,
  Bell,
  User,
  Clock,
  ShieldCheck,
  CheckCircle,
  Save,
  Flame,
  Sparkles
} from 'lucide-react';

export default function Settings() {
  const { user, refreshUser } = useAuth();
  const { pushEnabled, requestPushPermission, showBrowserNotification } = useNotifications();

  const [settings, setSettings] = useState({
    enableDailyReminders: true,
    reminderTime: '09:00',
    enablePushNotifications: true,
    enableStreakAlerts: true,
    enableAffirmations: true,
  });

  const [fullName, setFullName] = useState(user?.fullName || '');
  const [saveSuccess, setSaveSuccess] = useState(false);
  const [isSaving, setIsSaving] = useState(false);

  useEffect(() => {
    loadSettings();
    if (user) {
      setFullName(user.fullName);
    }
  }, [user]);

  const loadSettings = async () => {
    try {
      const data = await notificationApi.getSettings();
      if (data) {
        setSettings({
          enableDailyReminders: data.enableDailyReminders !== undefined ? data.enableDailyReminders : true,
          reminderTime: data.reminderTime || '09:00',
          enablePushNotifications: data.enablePushNotifications !== undefined ? data.enablePushNotifications : true,
          enableStreakAlerts: data.enableStreakAlerts !== undefined ? data.enableStreakAlerts : true,
          enableAffirmations: data.enableAffirmations !== undefined ? data.enableAffirmations : true,
        });
      }
    } catch (err) {
      console.error('Failed to load settings:', err);
    }
  };

  const handleSaveSettings = async (e) => {
    e.preventDefault();
    setIsSaving(true);
    setSaveSuccess(false);

    try {
      await Promise.all([
        notificationApi.updateSettings(settings),
        authApi.updateProfile({ fullName }),
      ]);
      await refreshUser();
      setSaveSuccess(true);
      setTimeout(() => setSaveSuccess(false), 3000);
    } catch (err) {
      console.error('Failed to save settings:', err);
    } finally {
      setIsSaving(false);
    }
  };

  const handleTestNotification = () => {
    showBrowserNotification(
      'Daily Mental Health Check-in 🌿',
      'How are you feeling today? Take 2 minutes with your companion Serene.'
    );
  };

  return (
    <div className="max-w-2xl mx-auto space-y-6 animate-in fade-in duration-300">
      <div>
        <h1 className="text-2xl font-extrabold text-slate-800">Preferences & Reminders</h1>
        <p className="text-xs text-slate-500 mt-0.5">
          Configure your daily push notifications, check-in schedules, and user profile
        </p>
      </div>

      {saveSuccess && (
        <div className="p-4 bg-emerald-50 border border-emerald-200 text-emerald-800 rounded-2xl text-xs font-bold flex items-center space-x-2">
          <CheckCircle className="w-4 h-4 text-emerald-600" />
          <span>Settings successfully updated!</span>
        </div>
      )}

      <form onSubmit={handleSaveSettings} className="space-y-6">
        {/* Profile Details Card */}
        <div className="bg-white rounded-3xl p-6 border border-slate-200/80 shadow-sm space-y-4">
          <h2 className="text-sm font-bold text-slate-800 flex items-center space-x-2 pb-3 border-b border-slate-100">
            <User className="w-4 h-4 text-teal-600" />
            <span>Profile Information</span>
          </h2>

          <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Full Name</label>
              <input
                type="text"
                value={fullName}
                onChange={(e) => setFullName(e.target.value)}
                className="w-full text-xs p-2.5 rounded-xl border border-slate-200 focus:ring-2 focus:ring-teal-500"
              />
            </div>
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">Username</label>
              <input
                type="text"
                disabled
                value={user?.username || ''}
                className="w-full text-xs p-2.5 rounded-xl border border-slate-200 bg-slate-50 text-slate-400 cursor-not-allowed"
              />
            </div>
          </div>
        </div>

        {/* Daily Push Notification Settings Card */}
        <div className="bg-white rounded-3xl p-6 border border-slate-200/80 shadow-sm space-y-5">
          <h2 className="text-sm font-bold text-slate-800 flex items-center space-x-2 pb-3 border-b border-slate-100">
            <Bell className="w-4 h-4 text-teal-600" />
            <span>Daily Push & Browser Reminders</span>
          </h2>

          {/* Browser Push Permission Status */}
          <div className="p-3.5 rounded-2xl bg-slate-50 border border-slate-200 flex items-center justify-between">
            <div>
              <span className="text-xs font-bold text-slate-800 block">Web Push Notifications</span>
              <span className="text-[11px] text-slate-500">
                {pushEnabled ? 'Permission granted in this browser' : 'Permission not yet enabled'}
              </span>
            </div>
            {!pushEnabled ? (
              <button
                type="button"
                onClick={requestPushPermission}
                className="px-3 py-1.5 bg-teal-600 hover:bg-teal-700 text-white rounded-xl text-xs font-bold shadow-xs"
              >
                Enable Push
              </button>
            ) : (
              <button
                type="button"
                onClick={handleTestNotification}
                className="px-3 py-1.5 bg-slate-200 hover:bg-slate-300 text-slate-700 rounded-xl text-xs font-semibold"
              >
                Send Test
              </button>
            )}
          </div>

          {/* Reminder Time Picker */}
          <div className="flex items-center justify-between p-3.5 rounded-2xl bg-slate-50 border border-slate-200">
            <div className="flex items-center space-x-3">
              <Clock className="w-5 h-5 text-indigo-600" />
              <div>
                <span className="text-xs font-bold text-slate-800 block">Scheduled Check-in Time</span>
                <span className="text-[11px] text-slate-500">When Serene sends your daily companion reminder</span>
              </div>
            </div>
            <input
              type="time"
              value={settings.reminderTime}
              onChange={(e) => setSettings({ ...settings, reminderTime: e.target.value })}
              className="p-2 text-xs font-bold bg-white border border-slate-200 rounded-xl focus:ring-2 focus:ring-teal-500"
            />
          </div>

          {/* Toggles */}
          <div className="space-y-3 pt-2">
            <label className="flex items-center justify-between p-2 hover:bg-slate-50 rounded-xl cursor-pointer">
              <div>
                <span className="text-xs font-bold text-slate-700 block">Enable Daily Check-in Prompts</span>
                <span className="text-[10px] text-slate-500">Receive companion check-in nudges</span>
              </div>
              <input
                type="checkbox"
                checked={settings.enableDailyReminders}
                onChange={(e) => setSettings({ ...settings, enableDailyReminders: e.target.checked })}
                className="w-4 h-4 accent-teal-600 rounded"
              />
            </label>

            <label className="flex items-center justify-between p-2 hover:bg-slate-50 rounded-xl cursor-pointer">
              <div>
                <span className="text-xs font-bold text-slate-700 block">Streak Protection Alerts</span>
                <span className="text-[10px] text-slate-500">Remind before streak breaks</span>
              </div>
              <input
                type="checkbox"
                checked={settings.enableStreakAlerts}
                onChange={(e) => setSettings({ ...settings, enableStreakAlerts: e.target.checked })}
                className="w-4 h-4 accent-teal-600 rounded"
              />
            </label>

            <label className="flex items-center justify-between p-2 hover:bg-slate-50 rounded-xl cursor-pointer">
              <div>
                <span className="text-xs font-bold text-slate-700 block">Motivational Affirmations</span>
                <span className="text-[10px] text-slate-500">Gentle psychological grounding quotes</span>
              </div>
              <input
                type="checkbox"
                checked={settings.enableAffirmations}
                onChange={(e) => setSettings({ ...settings, enableAffirmations: e.target.checked })}
                className="w-4 h-4 accent-teal-600 rounded"
              />
            </label>
          </div>
        </div>

        {/* Save Button */}
        <button
          type="submit"
          disabled={isSaving}
          className="w-full py-3.5 bg-teal-600 hover:bg-teal-700 text-white rounded-2xl text-xs font-bold shadow-md shadow-teal-600/20 flex items-center justify-center space-x-2 transition-all hover:scale-101 disabled:opacity-50"
        >
          <Save className="w-4 h-4" />
          <span>{isSaving ? 'Saving Changes...' : 'Save Preferences'}</span>
        </button>
      </form>
    </div>
  );
}
