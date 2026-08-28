import React, { useState, useEffect } from 'react';
import { dashboardApi } from '../api/dashboardApi';
import { useAuth } from '../context/AuthContext';
import { Link } from 'react-router-dom';
import {
  Activity,
  Flame,
  TrendingDown,
  TrendingUp,
  MessageSquareHeart,
  ClipboardList,
  Sparkles,
  Wind,
  ShieldCheck,
  Zap,
  ArrowRight,
  CheckCircle2,
  Calendar,
  Layers,
  Heart
} from 'lucide-react';
import {
  ResponsiveContainer,
  AreaChart,
  Area,
  XAxis,
  YAxis,
  Tooltip,
  CartesianGrid,
  BarChart,
  Bar,
  Cell,
  PieChart,
  Pie,
} from 'recharts';

export default function Dashboard() {
  const { user } = useAuth();
  const [metrics, setMetrics] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    fetchDashboardData();
  }, []);

  const fetchDashboardData = async () => {
    try {
      setLoading(true);
      const data = await dashboardApi.getMetrics();
      setMetrics(data);
    } catch (err) {
      console.error('Failed to load dashboard metrics:', err);
      setError('Could not connect to the backend server. Please verify Spring Boot is running.');
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <div className="flex items-center justify-center min-h-[60vh]">
        <div className="text-center">
          <div className="w-12 h-12 border-4 border-teal-500 border-t-transparent rounded-full animate-spin mx-auto mb-4"></div>
          <p className="text-xs font-semibold text-slate-500 uppercase tracking-wider">
            Loading Real-Time Analytics...
          </p>
        </div>
      </div>
    );
  }

  const stressScore = metrics?.currentStressScore || 25;
  const stressCategory = metrics?.currentStressCategory || 'LOW';

  const getScoreColor = (score) => {
    if (score <= 30) return { text: 'text-emerald-600', bg: 'bg-emerald-50', border: 'border-emerald-200', bar: '#10b981' };
    if (score <= 65) return { text: 'text-cyan-600', bg: 'bg-cyan-50', border: 'border-cyan-200', bar: '#06b6d4' };
    if (score <= 85) return { text: 'text-amber-600', bg: 'bg-amber-50', border: 'border-amber-200', bar: '#f59e0b' };
    return { text: 'text-rose-600', bg: 'bg-rose-50', border: 'border-rose-200', bar: '#f43f5e' };
  };

  const scoreTheme = getScoreColor(stressScore);

  const pieColors = ['#14b8a6', '#6366f1', '#f59e0b', '#f43f5e', '#8b5cf6'];

  return (
    <div className="space-y-8 animate-in fade-in duration-300">
      {/* Welcome Banner */}
      <div className="bg-gradient-to-r from-teal-700 via-teal-800 to-indigo-900 rounded-3xl p-6 md:p-8 text-white shadow-xl shadow-teal-900/10 relative overflow-hidden">
        <div className="absolute top-0 right-0 w-80 h-80 bg-white/5 rounded-full blur-2xl pointer-events-none"></div>

        <div className="relative z-10 flex flex-col md:flex-row md:items-center justify-between gap-6">
          <div>
            <div className="flex items-center space-x-2 text-teal-200 text-xs font-bold uppercase tracking-wider mb-2">
              <Sparkles className="w-4 h-4" />
              <span>Real-Time Mental Wellness Hub</span>
            </div>
            <h1 className="text-2xl md:text-3xl font-extrabold tracking-tight">
              Good day, {user?.fullName || 'Friend'}! 🌿
            </h1>
            <p className="text-teal-100 text-xs md:text-sm max-w-xl mt-1.5 leading-relaxed">
              Your empathetic companion is active. Track real-time stress signals, maintain daily resilience streaks, and access tailored coping strategies.
            </p>
          </div>

          <div className="flex items-center space-x-3">
            <Link
              to="/chat"
              className="px-5 py-3 bg-white text-teal-900 hover:bg-teal-50 rounded-2xl text-xs font-bold shadow-md transition-all hover:scale-105 flex items-center space-x-2"
            >
              <MessageSquareHeart className="w-4 h-4 text-teal-700" />
              <span>Start Daily Check-in</span>
            </Link>
          </div>
        </div>
      </div>

      {/* Primary Metrics Grid */}
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
        {/* 1. Real-time Stress Gauge Card */}
        <div className={`p-5 rounded-3xl border ${scoreTheme.bg} ${scoreTheme.border} transition-all`}>
          <div className="flex items-center justify-between mb-3">
            <span className="text-xs font-bold text-slate-600">Current Stress Index</span>
            <span className={`px-2 py-0.5 rounded-full text-[10px] font-extrabold uppercase ${scoreTheme.bg} ${scoreTheme.text}`}>
              {stressCategory}
            </span>
          </div>
          <div className="flex items-baseline space-x-2">
            <span className={`text-4xl font-black ${scoreTheme.text}`}>{stressScore}%</span>
            <span className="text-xs text-slate-500">/ 100</span>
          </div>
          {/* Progress bar */}
          <div className="w-full bg-slate-200/80 rounded-full h-2 mt-3 overflow-hidden">
            <div
              className="h-full rounded-full transition-all duration-500"
              style={{ width: `${Math.min(100, stressScore)}%`, backgroundColor: scoreTheme.bar }}
            ></div>
          </div>
          <span className="text-[11px] text-slate-500 block mt-2">
            7-day avg: <strong className="text-slate-700">{metrics?.sevenDayAverageScore || stressScore}%</strong>
          </span>
        </div>

        {/* 2. Daily Check-in Streak */}
        <div className="p-5 rounded-3xl border border-amber-200/80 bg-amber-50/50">
          <div className="flex items-center justify-between mb-3">
            <span className="text-xs font-bold text-slate-600">Consistency Streak</span>
            <div className="p-1.5 rounded-xl bg-amber-100 text-amber-700">
              <Flame className="w-4 h-4 fill-amber-500 text-amber-600" />
            </div>
          </div>
          <div className="flex items-baseline space-x-2">
            <span className="text-4xl font-black text-amber-800">{metrics?.streakCount || 1}</span>
            <span className="text-xs font-bold text-amber-700">consecutive days</span>
          </div>
          <p className="text-[11px] text-slate-600 mt-2.5 leading-snug">
            {metrics?.streakCount >= 7
              ? '🔥 Super streak active! Excellent dedication to mental wellness.'
              : 'Keep checking in daily to build habit resilience.'}
          </p>
        </div>

        {/* 3. Baseline Comparison */}
        <div className="p-5 rounded-3xl border border-indigo-200/80 bg-indigo-50/50">
          <div className="flex items-center justify-between mb-3">
            <span className="text-xs font-bold text-slate-600">Baseline Shift</span>
            <div className="p-1.5 rounded-xl bg-indigo-100 text-indigo-700">
              <ClipboardList className="w-4 h-4" />
            </div>
          </div>
          <div className="flex items-baseline space-x-2">
            <span className="text-3xl font-black text-indigo-900">
              {metrics?.baselineStressScore ? `${metrics.baselineStressScore}%` : 'Not Set'}
            </span>
            {metrics?.stressChangeFromBaseline !== undefined && (
              <span
                className={`text-xs font-bold flex items-center ${
                  metrics.stressChangeFromBaseline <= 0 ? 'text-emerald-700' : 'text-rose-700'
                }`}
              >
                {metrics.stressChangeFromBaseline <= 0 ? (
                  <TrendingDown className="w-3.5 h-3.5 mr-0.5" />
                ) : (
                  <TrendingUp className="w-3.5 h-3.5 mr-0.5" />
                )}
                {Math.abs(metrics.stressChangeFromBaseline)}%
              </span>
            )}
          </div>
          <p className="text-[11px] text-slate-600 mt-2.5">
            Initial Mode 2 psychological baseline rating
          </p>
        </div>

        {/* 4. Coping Exercises Completed */}
        <div className="p-5 rounded-3xl border border-teal-200/80 bg-teal-50/50">
          <div className="flex items-center justify-between mb-3">
            <span className="text-xs font-bold text-slate-600">Coping Interventions</span>
            <div className="p-1.5 rounded-xl bg-teal-100 text-teal-700">
              <Wind className="w-4 h-4" />
            </div>
          </div>
          <div className="flex items-baseline space-x-2">
            <span className="text-4xl font-black text-teal-900">
              {metrics?.totalCopingExercisesCompleted || 0}
            </span>
            <span className="text-xs font-bold text-teal-700">completed</span>
          </div>
          <span className="text-[11px] text-slate-600 block mt-2.5">
            Avg reduction: <strong className="text-teal-800">-{metrics?.averageStressReductionPoints || 0} pts</strong> per exercise
          </span>
        </div>
      </div>

      {/* Mode Navigation Cards (Interactive Quick Launchers) */}
      <div>
        <div className="flex items-center justify-between mb-4">
          <h2 className="text-base font-bold text-slate-800 flex items-center space-x-2">
            <Layers className="w-4 h-4 text-teal-600" />
            <span>Interactive Operational Modes</span>
          </h2>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-3 gap-5">
          {/* Mode 1 Card */}
          <Link
            to="/chat"
            className="p-6 rounded-3xl bg-white border border-slate-200/80 hover:border-teal-400 hover:shadow-lg transition-all group flex flex-col justify-between"
          >
            <div>
              <div className="w-12 h-12 rounded-2xl bg-teal-100 text-teal-700 flex items-center justify-center mb-4 group-hover:scale-110 transition-transform">
                <MessageSquareHeart className="w-6 h-6" />
              </div>
              <span className="text-[10px] font-bold uppercase tracking-wider text-teal-700 bg-teal-50 px-2 py-0.5 rounded-md">
                Mode 1 • Real-Time AI
              </span>
              <h3 className="text-base font-bold text-slate-800 mt-2 mb-1.5">
                Daily Companion Chatbot
              </h3>
              <p className="text-xs text-slate-600 leading-relaxed">
                Adaptive question flow, instant sentiment & stress classification, and conversational empathy with Serene.
              </p>
            </div>
            <div className="pt-4 mt-4 border-t border-slate-100 flex items-center justify-between text-xs font-bold text-teal-700">
              <span>Open Companion Chat</span>
              <ArrowRight className="w-4 h-4 group-hover:translate-x-1 transition-transform" />
            </div>
          </Link>

          {/* Mode 2 Card */}
          <Link
            to="/questionnaire"
            className="p-6 rounded-3xl bg-white border border-slate-200/80 hover:border-indigo-400 hover:shadow-lg transition-all group flex flex-col justify-between"
          >
            <div>
              <div className="w-12 h-12 rounded-2xl bg-indigo-100 text-indigo-700 flex items-center justify-center mb-4 group-hover:scale-110 transition-transform">
                <ClipboardList className="w-6 h-6" />
              </div>
              <span className="text-[10px] font-bold uppercase tracking-wider text-indigo-700 bg-indigo-50 px-2 py-0.5 rounded-md">
                Mode 2 • Baseline Analysis
              </span>
              <h3 className="text-base font-bold text-slate-800 mt-2 mb-1.5">
                Psychological Questionnaire
              </h3>
              <p className="text-xs text-slate-600 leading-relaxed">
                Standardized PSS-10 & GAD-7 assessment combined with sleep and workload analysis to establish your baseline.
              </p>
            </div>
            <div className="pt-4 mt-4 border-t border-slate-100 flex items-center justify-between text-xs font-bold text-indigo-700">
              <span>{user?.hasCompletedBaseline ? 'Retake Baseline Test' : 'Start Baseline Assessment'}</span>
              <ArrowRight className="w-4 h-4 group-hover:translate-x-1 transition-transform" />
            </div>
          </Link>

          {/* Mode 3 Card */}
          <Link
            to="/suggestions"
            className="p-6 rounded-3xl bg-white border border-slate-200/80 hover:border-emerald-400 hover:shadow-lg transition-all group flex flex-col justify-between"
          >
            <div>
              <div className="w-12 h-12 rounded-2xl bg-emerald-100 text-emerald-700 flex items-center justify-center mb-4 group-hover:scale-110 transition-transform">
                <Sparkles className="w-6 h-6" />
              </div>
              <span className="text-[10px] font-bold uppercase tracking-wider text-emerald-700 bg-emerald-50 px-2 py-0.5 rounded-md">
                Mode 3 • Personalized Interventions
              </span>
              <h3 className="text-base font-bold text-slate-800 mt-2 mb-1.5">
                Suggestion & Coping Hub
              </h3>
              <p className="text-xs text-slate-600 leading-relaxed">
                Interactive 4-7-8 Breathing, 5-4-3-2-1 Grounding, Ambient Soundscapes, and emergency support.
              </p>
            </div>
            <div className="pt-4 mt-4 border-t border-slate-100 flex items-center justify-between text-xs font-bold text-emerald-700">
              <span>Explore Coping Tools</span>
              <ArrowRight className="w-4 h-4 group-hover:translate-x-1 transition-transform" />
            </div>
          </Link>
        </div>
      </div>

      {/* Trend Charts Section */}
      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        {/* Left 2 Cols: Real-time Stress Trend Line Chart */}
        <div className="lg:col-span-2 bg-white rounded-3xl p-6 border border-slate-200/80 shadow-sm">
          <div className="flex items-center justify-between mb-4">
            <div>
              <h3 className="text-sm font-bold text-slate-800">Stress Score Timeline</h3>
              <p className="text-[11px] text-slate-500">Real-time fluctuations mapped across recent check-ins</p>
            </div>
            <div className="flex items-center space-x-3 text-[11px] font-semibold">
              <span className="flex items-center text-emerald-600">
                <span className="w-2 h-2 rounded-full bg-emerald-500 mr-1.5"></span> Calm (&lt;30%)
              </span>
              <span className="flex items-center text-rose-600">
                <span className="w-2 h-2 rounded-full bg-rose-500 mr-1.5"></span> Elevated (&gt;65%)
              </span>
            </div>
          </div>

          <div className="h-64 w-full">
            <ResponsiveContainer width="100%" height="100%">
              <AreaChart data={metrics?.trendData || []} margin={{ top: 10, right: 10, left: -20, bottom: 0 }}>
                <defs>
                  <linearGradient id="stressGrad" x1="0" y1="0" x2="0" y2="1">
                    <stop offset="5%" stopColor="#14b8a6" stopOpacity={0.4} />
                    <stop offset="95%" stopColor="#14b8a6" stopOpacity={0.0} />
                  </linearGradient>
                </defs>
                <CartesianGrid strokeDasharray="3 3" stroke="#f1f5f9" />
                <XAxis dataKey="date" tick={{ fontSize: 10, fill: '#94a3b8' }} />
                <YAxis domain={[0, 100]} tick={{ fontSize: 10, fill: '#94a3b8' }} />
                <Tooltip
                  content={({ active, payload, label }) => {
                    if (active && payload && payload.length) {
                      const d = payload[0].payload;
                      return (
                        <div className="bg-slate-900 text-white p-3 rounded-2xl text-xs shadow-xl">
                          <span className="font-bold block">{label}</span>
                          <span className="text-teal-400 font-extrabold text-sm">
                            Stress: {d.stressScore}% ({d.stressCategory})
                          </span>
                          <span className="text-slate-300 block text-[10px]">Sentiment: {d.sentiment}</span>
                        </div>
                      );
                    }
                    return null;
                  }}
                />
                <Area
                  type="monotone"
                  dataKey="stressScore"
                  stroke="#0d9488"
                  strokeWidth={2.5}
                  fillOpacity={1}
                  fill="url(#stressGrad)"
                />
              </AreaChart>
            </ResponsiveContainer>
          </div>
        </div>

        {/* Right Col: Top Triggers Distribution */}
        <div className="bg-white rounded-3xl p-6 border border-slate-200/80 shadow-sm flex flex-col justify-between">
          <div>
            <h3 className="text-sm font-bold text-slate-800 mb-1">Top Stress Triggers</h3>
            <p className="text-[11px] text-slate-500 mb-4">Detected root factors from your companion conversations</p>

            {metrics?.triggerBreakdown && metrics.triggerBreakdown.length > 0 ? (
              <div className="space-y-3">
                {metrics.triggerBreakdown.slice(0, 5).map((item, idx) => (
                  <div key={idx} className="space-y-1">
                    <div className="flex justify-between text-xs font-semibold">
                      <span className="text-slate-700">{item.trigger}</span>
                      <span className="text-slate-500">{item.percentage}%</span>
                    </div>
                    <div className="w-full bg-slate-100 rounded-full h-2 overflow-hidden">
                      <div
                        className="h-full rounded-full"
                        style={{
                          width: `${item.percentage}%`,
                          backgroundColor: pieColors[idx % pieColors.length],
                        }}
                      ></div>
                    </div>
                  </div>
                ))}
              </div>
            ) : (
              <div className="text-center py-8 text-slate-400 text-xs">
                Complete a few daily check-ins to view detected trigger trends.
              </div>
            )}
          </div>

          {/* AI Weekly Insight Card */}
          <div className="p-3.5 rounded-2xl bg-teal-50/70 border border-teal-100 mt-4 text-xs">
            <div className="flex items-center space-x-1.5 text-teal-900 font-bold mb-1">
              <Sparkles className="w-3.5 h-3.5 text-teal-600" />
              <span>AI Weekly Reflection</span>
            </div>
            <p className="text-slate-600 text-[11px] leading-relaxed">
              {metrics?.weeklyInsight || 'Your nervous system metrics are being calibrated. Continue regular check-ins.'}
            </p>
          </div>
        </div>
      </div>
    </div>
  );
}
