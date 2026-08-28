import React, { useState } from 'react';
import { useAuth } from '../context/AuthContext';
import { useNotifications } from '../context/NotificationContext';
import { Flame, Bell, LogOut, Heart, LifeBuoy, User } from 'lucide-react';
import { Link, useNavigate } from 'react-router-dom';
import NotificationCenter from './NotificationCenter';
import SOSModal from './SOSModal';

export default function Navbar() {
  const { user, logout } = useAuth();
  const { unreadCount } = useNotifications();
  const navigate = useNavigate();
  const [showNotifs, setShowNotifs] = useState(false);
  const [showSOS, setShowSOS] = useState(false);

  const getStressBadge = () => {
    if (!user || !user.baselineCategory) return null;
    const cat = user.baselineCategory.toUpperCase();
    if (cat === 'LOW') {
      return (
        <span className="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-semibold bg-emerald-100 text-emerald-800 border border-emerald-200">
          <span className="w-1.5 h-1.5 mr-1.5 rounded-full bg-emerald-500"></span>
          Calm / Balanced
        </span>
      );
    } else if (cat === 'MODERATE') {
      return (
        <span className="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-semibold bg-cyan-100 text-cyan-800 border border-cyan-200">
          <span className="w-1.5 h-1.5 mr-1.5 rounded-full bg-cyan-500"></span>
          Moderate Stress
        </span>
      );
    } else if (cat === 'HIGH' || cat === 'SEVERE') {
      return (
        <span className="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-semibold bg-rose-100 text-rose-800 border border-rose-200">
          <span className="w-1.5 h-1.5 mr-1.5 rounded-full bg-rose-500 animate-pulse"></span>
          Elevated Stress
        </span>
      );
    }
    return null;
  };

  return (
    <>
      <header className="sticky top-0 z-40 bg-white/85 backdrop-blur-md border-b border-slate-200/80 px-4 lg:px-8 py-3.5 flex items-center justify-between transition-all">
        {/* Left: Brand Logo & Tagline */}
        <div className="flex items-center space-x-3">
          <Link to="/dashboard" className="flex items-center space-x-2.5 group">
            <div className="w-10 h-10 rounded-xl bg-gradient-to-tr from-teal-600 to-indigo-600 flex items-center justify-center text-white shadow-md shadow-teal-500/20 group-hover:scale-105 transition-transform">
              <Heart className="w-5 h-5 fill-white/20" />
            </div>
            <div>
              <span className="text-xl font-bold bg-gradient-to-r from-teal-700 to-indigo-700 bg-clip-text text-transparent tracking-tight">
                SereneMind
              </span>
              <span className="hidden sm:inline-block text-[11px] font-medium text-slate-500 ml-2 px-1.5 py-0.5 bg-slate-100 rounded">
                AI Stress Companion
              </span>
            </div>
          </Link>
        </div>

        {/* Center: Mode Quick Switch Pills (Desktop) */}
        <div className="hidden md:flex items-center space-x-1.5 bg-slate-100/80 p-1 rounded-xl border border-slate-200/60">
          <Link
            to="/chat"
            className="px-3.5 py-1.5 text-xs font-semibold rounded-lg text-slate-700 hover:text-teal-700 hover:bg-white transition-all shadow-sm flex items-center space-x-1.5"
          >
            <span>💬 Mode 1: Companion</span>
          </Link>
          <Link
            to="/questionnaire"
            className="px-3.5 py-1.5 text-xs font-semibold rounded-lg text-slate-700 hover:text-indigo-700 hover:bg-white transition-all shadow-sm flex items-center space-x-1.5"
          >
            <span>📋 Mode 2: Baseline</span>
          </Link>
          <Link
            to="/suggestions"
            className="px-3.5 py-1.5 text-xs font-semibold rounded-lg text-slate-700 hover:text-emerald-700 hover:bg-white transition-all shadow-sm flex items-center space-x-1.5"
          >
            <span>🌿 Mode 3: Coping Hub</span>
          </Link>
        </div>

        {/* Right: User Status & Actions */}
        <div className="flex items-center space-x-3">
          {/* Status Badge */}
          {getStressBadge()}

          {/* Daily Streak Counter */}
          <div
            className="flex items-center space-x-1.5 px-3 py-1.5 rounded-xl bg-amber-50 text-amber-800 border border-amber-200/70 shadow-xs"
            title="Daily Check-in Streak"
          >
            <Flame className="w-4 h-4 text-amber-500 fill-amber-400" />
            <span className="text-xs font-bold">{user?.streakCount || 1}d streak</span>
          </div>

          {/* SOS Crisis Button */}
          <button
            onClick={() => setShowSOS(true)}
            className="flex items-center space-x-1 px-2.5 py-1.5 rounded-xl text-rose-700 bg-rose-50 hover:bg-rose-100 border border-rose-200 text-xs font-semibold transition-colors"
            title="Crisis SOS & Lifelines"
          >
            <LifeBuoy className="w-4 h-4 text-rose-500" />
            <span className="hidden sm:inline">SOS Support</span>
          </button>

          {/* In-App Notification Bell */}
          <div className="relative">
            <button
              onClick={() => setShowNotifs(!showNotifs)}
              className="relative p-2 rounded-xl text-slate-600 hover:text-slate-900 hover:bg-slate-100 transition-colors"
              aria-label="Notifications"
            >
              <Bell className="w-5 h-5" />
              {unreadCount > 0 && (
                <span className="absolute top-1 right-1 w-4 h-4 bg-rose-500 text-white rounded-full text-[10px] font-bold flex items-center justify-center animate-pulse">
                  {unreadCount > 9 ? '9+' : unreadCount}
                </span>
              )}
            </button>
            {showNotifs && <NotificationCenter onClose={() => setShowNotifs(false)} />}
          </div>

          {/* User Profile & Logout */}
          <div className="flex items-center space-x-2 pl-2 border-l border-slate-200">
            <Link
              to="/settings"
              className="flex items-center space-x-2 text-xs font-medium text-slate-700 hover:text-teal-700"
            >
              <div className="w-8 h-8 rounded-full bg-teal-100 border border-teal-200 text-teal-800 font-bold flex items-center justify-center">
                {user?.fullName ? user.fullName[0].toUpperCase() : 'U'}
              </div>
              <span className="hidden lg:inline font-semibold">{user?.fullName?.split(' ')[0]}</span>
            </Link>

            <button
              onClick={() => {
                logout();
                navigate('/login');
              }}
              className="p-1.5 text-slate-400 hover:text-rose-600 rounded-lg hover:bg-rose-50 transition-colors"
              title="Sign Out"
            >
              <LogOut className="w-4 h-4" />
            </button>
          </div>
        </div>
      </header>

      {/* SOS Modal */}
      {showSOS && <SOSModal onClose={() => setShowSOS(false)} />}
    </>
  );
}
