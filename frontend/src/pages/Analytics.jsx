import React, { useState, useEffect } from 'react';
import { dashboardApi } from '../api/dashboardApi';
import { suggestionApi } from '../api/suggestionApi';
import {
  BarChart3,
  TrendingDown,
  TrendingUp,
  Activity,
  Calendar,
  Layers,
  Heart,
  Filter,
  Download
} from 'lucide-react';
import {
  ResponsiveContainer,
  BarChart,
  Bar,
  XAxis,
  YAxis,
  Tooltip,
  CartesianGrid,
  Cell,
  LineChart,
  Line,
} from 'recharts';

export default function Analytics() {
  const [metrics, setMetrics] = useState(null);
  const [history, setHistory] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadAnalytics();
  }, []);

  const loadAnalytics = async () => {
    try {
      setLoading(true);
      const [dash, hist] = await Promise.all([
        dashboardApi.getMetrics(),
        suggestionApi.getHistory(),
      ]);
      setMetrics(dash);
      setHistory(hist);
    } catch (err) {
      console.error('Failed to load analytics:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleExportSummary = () => {
    const dataStr = "data:text/json;charset=utf-8," + encodeURIComponent(JSON.stringify({ metrics, history }, null, 2));
    const downloadAnchor = document.createElement('a');
    downloadAnchor.setAttribute("href", dataStr);
    downloadAnchor.setAttribute("download", "mental_health_stress_report.json");
    document.body.appendChild(downloadAnchor);
    downloadAnchor.click();
    downloadAnchor.remove();
  };

  if (loading) {
    return (
      <div className="flex items-center justify-center min-h-[60vh]">
        <div className="w-12 h-12 border-4 border-teal-500 border-t-transparent rounded-full animate-spin"></div>
      </div>
    );
  }

  const triggerColors = ['#14b8a6', '#6366f1', '#f59e0b', '#06b6d4', '#ec4899', '#8b5cf6'];

  return (
    <div className="space-y-8 animate-in fade-in duration-300">
      {/* Header */}
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div>
          <span className="text-[10px] font-bold uppercase tracking-wider text-teal-600">
            Longitudinal Data & ML Insights
          </span>
          <h1 className="text-2xl font-extrabold text-slate-800">
            Stress & Resilience Analytics
          </h1>
          <p className="text-xs text-slate-500 mt-0.5">
            Detailed time-series telemetry from your companion chats and psychological questionnaires
          </p>
        </div>

        <button
          onClick={handleExportSummary}
          className="flex items-center space-x-2 px-4 py-2.5 rounded-xl bg-white border border-slate-200 text-slate-700 hover:bg-slate-50 text-xs font-bold shadow-xs transition-colors"
        >
          <Download className="w-4 h-4 text-teal-600" />
          <span>Export JSON Health Report</span>
        </button>
      </div>

      {/* KPI Cards */}
      <div className="grid grid-cols-1 sm:grid-cols-3 gap-4">
        <div className="p-5 rounded-3xl bg-white border border-slate-200/80 shadow-xs">
          <span className="text-xs font-bold text-slate-500 block mb-1">Total Recorded Telemetry Points</span>
          <div className="text-3xl font-extrabold text-slate-800">{metrics?.totalCheckIns || 0}</div>
          <span className="text-[11px] text-teal-600 font-semibold mt-1 block">Live real-time capture</span>
        </div>

        <div className="p-5 rounded-3xl bg-white border border-slate-200/80 shadow-xs">
          <span className="text-xs font-bold text-slate-500 block mb-1">Coping Interventions Practiced</span>
          <div className="text-3xl font-extrabold text-indigo-700">{history.length}</div>
          <span className="text-[11px] text-indigo-600 font-semibold mt-1 block">Evidence-based sessions</span>
        </div>

        <div className="p-5 rounded-3xl bg-white border border-slate-200/80 shadow-xs">
          <span className="text-xs font-bold text-slate-500 block mb-1">Average Stress Relief Delta</span>
          <div className="text-3xl font-extrabold text-emerald-600">
            -{metrics?.averageStressReductionPoints || 0} pts
          </div>
          <span className="text-[11px] text-emerald-600 font-semibold mt-1 block">Measured pre vs. post exercise</span>
        </div>
      </div>

      {/* Charts Grid */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        {/* Stress Trend Chart */}
        <div className="bg-white rounded-3xl p-6 border border-slate-200/80 shadow-sm">
          <h3 className="text-sm font-bold text-slate-800 mb-1">Stress Score Trajectory</h3>
          <p className="text-[11px] text-slate-500 mb-4">Historical progression of detected stress indices</p>
          <div className="h-64 w-full">
            <ResponsiveContainer width="100%" height="100%">
              <LineChart data={metrics?.trendData || []} margin={{ top: 10, right: 10, left: -20, bottom: 0 }}>
                <CartesianGrid strokeDasharray="3 3" stroke="#f1f5f9" />
                <XAxis dataKey="date" tick={{ fontSize: 10, fill: '#94a3b8' }} />
                <YAxis domain={[0, 100]} tick={{ fontSize: 10, fill: '#94a3b8' }} />
                <Tooltip />
                <Line
                  type="monotone"
                  dataKey="stressScore"
                  stroke="#0d9488"
                  strokeWidth={3}
                  dot={{ r: 4, fill: '#0d9488' }}
                  activeDot={{ r: 7 }}
                />
              </LineChart>
            </ResponsiveContainer>
          </div>
        </div>

        {/* Trigger Breakdown Chart */}
        <div className="bg-white rounded-3xl p-6 border border-slate-200/80 shadow-sm">
          <h3 className="text-sm font-bold text-slate-800 mb-1">Trigger Frequency Histogram</h3>
          <p className="text-[11px] text-slate-500 mb-4">Distribution of environmental and somatic stressors</p>
          <div className="h-64 w-full">
            <ResponsiveContainer width="100%" height="100%">
              <BarChart data={metrics?.triggerBreakdown || []} margin={{ top: 10, right: 10, left: -20, bottom: 0 }}>
                <CartesianGrid strokeDasharray="3 3" stroke="#f1f5f9" />
                <XAxis dataKey="trigger" tick={{ fontSize: 9, fill: '#64748b' }} interval={0} />
                <YAxis tick={{ fontSize: 10, fill: '#94a3b8' }} />
                <Tooltip />
                <Bar dataKey="count" radius={[8, 8, 0, 0]}>
                  {metrics?.triggerBreakdown?.map((entry, index) => (
                    <Cell key={`cell-${index}`} fill={triggerColors[index % triggerColors.length]} />
                  ))}
                </Bar>
              </BarChart>
            </ResponsiveContainer>
          </div>
        </div>
      </div>
    </div>
  );
}
