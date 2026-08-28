import React from 'react';
import { NavLink } from 'react-router-dom';
import {
  LayoutDashboard,
  MessageSquareHeart,
  ClipboardList,
  Sparkles,
  BarChart3,
  Settings,
  ShieldAlert,
  Wind
} from 'lucide-react';

export default function Sidebar() {
  const navItems = [
    {
      to: '/dashboard',
      icon: LayoutDashboard,
      label: 'Dashboard',
      badge: 'Live',
    },
    {
      to: '/chat',
      icon: MessageSquareHeart,
      label: 'Mode 1: Daily Companion',
      badge: 'ML Adaptive',
    },
    {
      to: '/questionnaire',
      icon: ClipboardList,
      label: 'Mode 2: Baseline Analysis',
      badge: 'PSS & GAD',
    },
    {
      to: '/suggestions',
      icon: Sparkles,
      label: 'Mode 3: Coping Hub',
      badge: 'Interventions',
    },
    {
      to: '/analytics',
      icon: BarChart3,
      label: 'Stress Analytics & Logs',
      badge: null,
    },
    {
      to: '/settings',
      icon: Settings,
      label: 'Settings & Notifications',
      badge: null,
    },
  ];

  return (
    <aside className="w-64 bg-white/70 backdrop-blur-md border-r border-slate-200/80 min-h-[calc(100vh-61px)] flex flex-col justify-between p-4 hidden md:flex">
      <div>
        <div className="px-3 mb-3 text-[11px] font-bold text-slate-400 uppercase tracking-wider">
          Wellness Architecture
        </div>
        <nav className="space-y-1.5">
          {navItems.map((item) => (
            <NavLink
              key={item.to}
              to={item.to}
              className={({ isActive }) =>
                `flex items-center justify-between px-3 py-2.5 rounded-xl text-xs font-semibold transition-all ${
                  isActive
                    ? 'bg-gradient-to-r from-teal-600 to-teal-700 text-white shadow-md shadow-teal-600/20'
                    : 'text-slate-600 hover:text-slate-900 hover:bg-slate-100/80'
                }`
              }
            >
              {({ isActive }) => (
                <>
                  <div className="flex items-center space-x-3">
                    <item.icon className={`w-4 h-4 ${isActive ? 'text-white' : 'text-slate-500'}`} />
                    <span>{item.label}</span>
                  </div>
                  {item.badge && (
                    <span
                      className={`text-[9px] px-1.5 py-0.5 rounded-md font-bold uppercase tracking-tight ${
                        isActive
                          ? 'bg-white/20 text-white'
                          : 'bg-teal-50 text-teal-700 border border-teal-200/50'
                      }`}
                    >
                      {item.badge}
                    </span>
                  )}
                </>
              )}
            </NavLink>
          ))}
        </nav>
      </div>

      {/* Gentle Daily Reminder Card in Sidebar */}
      <div className="p-3.5 rounded-2xl bg-gradient-to-br from-indigo-50/80 to-teal-50/80 border border-indigo-100/80 text-xs">
        <div className="flex items-center space-x-2 text-indigo-900 font-bold mb-1">
          <Wind className="w-4 h-4 text-teal-600" />
          <span>Micro-Check In</span>
        </div>
        <p className="text-slate-600 text-[11px] leading-relaxed mb-2.5">
          "You are allowed to take up space and pause whenever you need to recharge."
        </p>
        <NavLink
          to="/chat"
          className="inline-block text-[11px] font-bold text-teal-700 hover:text-teal-900 underline"
        >
          Chat with Serene →
        </NavLink>
      </div>
    </aside>
  );
}
