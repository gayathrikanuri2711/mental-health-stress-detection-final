import React, { useState, useEffect } from 'react';
import { suggestionApi } from '../api/suggestionApi';
import { useAuth } from '../context/AuthContext';
import {
  Sparkles,
  Wind,
  Eye,
  Volume2,
  LifeBuoy,
  BookOpen,
  Smile,
  CheckCircle2,
  Clock,
  Play,
  Heart,
  TrendingDown,
  ChevronRight,
  Filter
} from 'lucide-react';
import BreathingExercise from '../components/BreathingExercise';
import GroundingExercise from '../components/GroundingExercise';
import SoundPlayer from '../components/SoundPlayer';
import SOSModal from '../components/SOSModal';
import confetti from 'canvas-confetti';

export default function SuggestionMode() {
  const { user } = useAuth();
  const [strategies, setStrategies] = useState([]);
  const [history, setHistory] = useState([]);
  const [selectedFilter, setSelectedFilter] = useState('ALL'); // 'ALL', 'BREATHING', 'GROUNDING', 'MINDFULNESS', 'COGNITIVE', 'CRISIS'
  const [loading, setLoading] = useState(true);

  // Active Tool Modal State
  const [activeTool, setActiveTool] = useState(null); // 'BREATHING_478', 'GROUNDING_54321', 'SOUNDSCAPE', 'EMERGENCY_SOS', 'CUSTOM'
  const [activeStrategy, setActiveStrategy] = useState(null);

  // Feedback Rating Modal State
  const [showRatingModal, setShowRatingModal] = useState(false);
  const [preRating, setPreRating] = useState(7);
  const [postRating, setPostRating] = useState(4);
  const [feedbackNotes, setFeedbackNotes] = useState('');
  const [isLogging, setIsLogging] = useState(false);

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    try {
      setLoading(true);
      const [strats, hist] = await Promise.all([
        suggestionApi.getAll(),
        suggestionApi.getHistory(),
      ]);
      setStrategies(strats);
      setHistory(hist);
    } catch (err) {
      console.error('Failed to load suggestion mode data:', err);
    } finally {
      setLoading(false);
    }
  };

  const filteredStrategies = strategies.filter((s) => {
    if (selectedFilter === 'ALL') return true;
    return s.category.toUpperCase() === selectedFilter;
  });

  const handleLaunchStrategy = (strat) => {
    setActiveStrategy(strat);
    if (strat.isInteractive && strat.interactiveToolType) {
      setActiveTool(strat.interactiveToolType);
    } else {
      // Open reading/practice dialog with feedback logger
      setActiveTool('CUSTOM');
    }
  };

  const handleToolCompleted = (data) => {
    // Open the rating feedback dialog
    setShowRatingModal(true);
  };

  const handleSaveFeedback = async () => {
    if (!activeStrategy) return;
    setIsLogging(true);

    try {
      await suggestionApi.logCompletion({
        strategyId: activeStrategy.id,
        preStressRating: parseInt(preRating),
        postStressRating: parseInt(postRating),
        notes: feedbackNotes,
      });

      setShowRatingModal(false);
      setActiveTool(null);
      setActiveStrategy(null);
      setFeedbackNotes('');

      // Refresh history
      const updatedHist = await suggestionApi.getHistory();
      setHistory(updatedHist);

      confetti({
        particleCount: 80,
        spread: 60,
        origin: { y: 0.6 },
      });
    } catch (err) {
      console.error('Failed to log completion:', err);
    } finally {
      setIsLogging(false);
    }
  };

  const getIcon = (iconName) => {
    switch (iconName) {
      case 'Wind':
        return <Wind className="w-5 h-5 text-emerald-600" />;
      case 'Eye':
        return <Eye className="w-5 h-5 text-indigo-600" />;
      case 'Volume2':
        return <Volume2 className="w-5 h-5 text-teal-600" />;
      case 'LifeBuoy':
        return <LifeBuoy className="w-5 h-5 text-rose-600" />;
      case 'BookOpen':
        return <BookOpen className="w-5 h-5 text-violet-600" />;
      default:
        return <Smile className="w-5 h-5 text-cyan-600" />;
    }
  };

  return (
    <div className="space-y-8 animate-in fade-in duration-300">
      {/* Header Banner */}
      <div className="bg-gradient-to-r from-teal-700 to-emerald-800 rounded-3xl p-6 md:p-8 text-white shadow-lg flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div>
          <div className="flex items-center space-x-2 text-teal-200 text-xs font-bold uppercase tracking-wider mb-1.5">
            <Sparkles className="w-4 h-4" />
            <span>Mode 3 • Personalized Intervention Hub</span>
          </div>
          <h1 className="text-2xl md:text-3xl font-extrabold tracking-tight">
            Evidence-Based Coping Strategies
          </h1>
          <p className="text-xs text-teal-100 max-w-xl mt-1 leading-relaxed">
            Targeted neuro-regulation exercises, autonomic breathing protocols, and cognitive reframing designed to downregulate acute stress.
          </p>
        </div>

        {/* Quick Recommended Tool Shortcut */}
        <button
          onClick={() => {
            setActiveStrategy(strategies[0] || { id: 1, title: '4-7-8 Parasympathetic Breathing' });
            setActiveTool('BREATHING_478');
          }}
          className="px-5 py-3 bg-white text-teal-900 hover:bg-teal-50 rounded-2xl text-xs font-bold shadow-md flex items-center space-x-2 flex-shrink-0 transition-transform hover:scale-105"
        >
          <Wind className="w-4 h-4 text-teal-600" />
          <span>Quick 4-7-8 Breathing</span>
        </button>
      </div>

      {/* Category Filter Pills */}
      <div className="flex items-center space-x-2 overflow-x-auto pb-1 text-xs font-semibold">
        <span className="text-slate-400 flex items-center space-x-1 pl-1">
          <Filter className="w-3.5 h-3.5" />
          <span>Filter:</span>
        </span>
        {[
          { id: 'ALL', label: 'All Interventions' },
          { id: 'BREATHING', label: '🫁 Breathing Pacing' },
          { id: 'GROUNDING', label: '👁️ Sensory Grounding' },
          { id: 'MINDFULNESS', label: '🎧 Audio Soundscapes' },
          { id: 'PHYSICAL', label: '🧘 Somatic Relaxation' },
          { id: 'COGNITIVE', label: '📖 Gratitude & Focus' },
          { id: 'CRISIS', label: '🛟 Crisis Support' },
        ].map((tab) => (
          <button
            key={tab.id}
            onClick={() => setSelectedFilter(tab.id)}
            className={`px-4 py-2 rounded-xl whitespace-nowrap transition-all ${
              selectedFilter === tab.id
                ? 'bg-teal-600 text-white shadow-sm font-bold'
                : 'bg-white text-slate-600 hover:bg-slate-100 border border-slate-200/80'
            }`}
          >
            {tab.label}
          </button>
        ))}
      </div>

      {/* Coping Strategies Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-5">
        {filteredStrategies.map((strat) => (
          <div
            key={strat.id}
            className="bg-white rounded-3xl p-6 border border-slate-200/80 hover:border-teal-400 hover:shadow-md transition-all flex flex-col justify-between"
          >
            <div>
              <div className="flex items-center justify-between mb-3">
                <div className="w-10 h-10 rounded-2xl bg-slate-50 border border-slate-200 flex items-center justify-center">
                  {getIcon(strat.iconName)}
                </div>
                <div className="flex items-center space-x-1.5 text-[10px] font-bold">
                  <span className="px-2 py-0.5 rounded-md bg-slate-100 text-slate-600">
                    {strat.category}
                  </span>
                  <span className="px-2 py-0.5 rounded-md bg-teal-50 text-teal-800 border border-teal-200/60 flex items-center space-x-1">
                    <Clock className="w-3 h-3 text-teal-600 mr-0.5" />
                    <span>{strat.durationMinutes} min</span>
                  </span>
                </div>
              </div>

              <h3 className="text-base font-bold text-slate-800 mb-1.5">{strat.title}</h3>
              <p className="text-xs text-slate-600 leading-relaxed mb-4">{strat.description}</p>
            </div>

            <button
              onClick={() => handleLaunchStrategy(strat)}
              className="w-full py-2.5 px-4 bg-slate-50 hover:bg-teal-600 hover:text-white text-teal-800 border border-teal-200/80 rounded-xl text-xs font-bold transition-all flex items-center justify-center space-x-2 group"
            >
              <span>{strat.isInteractive ? 'Launch Interactive Tool' : 'View Instructions'}</span>
              <ChevronRight className="w-4 h-4 group-hover:translate-x-1 transition-transform" />
            </button>
          </div>
        ))}
      </div>

      {/* Coping Effectiveness History Table */}
      {history.length > 0 && (
        <div className="bg-white rounded-3xl p-6 border border-slate-200/80 shadow-sm space-y-4">
          <div className="flex items-center justify-between">
            <div>
              <h3 className="text-sm font-bold text-slate-800">Your Coping Effectiveness Log</h3>
              <p className="text-[11px] text-slate-500">Quantifying stress point reduction before vs. after exercises</p>
            </div>
            <span className="text-xs font-bold text-teal-700 bg-teal-50 px-2.5 py-1 rounded-xl border border-teal-200">
              {history.length} logged sessions
            </span>
          </div>

          <div className="overflow-x-auto">
            <table className="w-full text-left text-xs">
              <thead className="bg-slate-50 text-slate-400 font-bold uppercase text-[10px] border-b border-slate-100">
                <tr>
                  <th className="p-3">Intervention</th>
                  <th className="p-3">Pre Rating</th>
                  <th className="p-3">Post Rating</th>
                  <th className="p-3">Reduction</th>
                  <th className="p-3">Notes</th>
                  <th className="p-3 text-right">Date</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-slate-100">
                {history.slice(0, 8).map((log) => (
                  <tr key={log.id} className="hover:bg-slate-50/70 transition-colors">
                    <td className="p-3 font-bold text-slate-800">{log.strategyTitle}</td>
                    <td className="p-3 text-slate-600">{log.preStressRating}/10</td>
                    <td className="p-3 text-slate-600">{log.postStressRating}/10</td>
                    <td className="p-3">
                      <span className="inline-flex items-center px-2 py-0.5 rounded-full text-[10px] font-bold bg-emerald-100 text-emerald-800">
                        <TrendingDown className="w-3 h-3 mr-1 text-emerald-600" />
                        -{log.stressReduction} pts
                      </span>
                    </td>
                    <td className="p-3 text-slate-500 text-[11px] max-w-xs truncate">{log.notes || '—'}</td>
                    <td className="p-3 text-right text-slate-400 text-[10px]">
                      {new Date(log.completedAt).toLocaleDateString()}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}

      {/* Interactive Tool Modal */}
      {activeTool && (
        <div className="fixed inset-0 z-50 bg-slate-900/60 backdrop-blur-sm flex items-center justify-center p-4">
          <div className="bg-white rounded-3xl max-w-xl w-full p-4 relative shadow-2xl animate-in zoom-in-95 duration-200">
            <button
              onClick={() => {
                setActiveTool(null);
                setActiveStrategy(null);
              }}
              className="absolute top-4 right-4 text-slate-400 hover:text-slate-700 text-xs font-bold bg-slate-100 p-2 rounded-xl"
            >
              ✕ Close
            </button>

            <div className="pt-4">
              {activeTool === 'BREATHING_478' && (
                <BreathingExercise onComplete={handleToolCompleted} />
              )}
              {activeTool === 'GROUNDING_54321' && (
                <GroundingExercise onComplete={handleToolCompleted} />
              )}
              {activeTool === 'SOUNDSCAPE' && (
                <div className="space-y-4">
                  <SoundPlayer />
                  <div className="text-center pt-2">
                    <button
                      onClick={handleToolCompleted}
                      className="px-6 py-2.5 bg-teal-600 text-white rounded-xl text-xs font-bold hover:bg-teal-700"
                    >
                      Finished Listening (Log Reflection)
                    </button>
                  </div>
                </div>
              )}
              {activeTool === 'EMERGENCY_SOS' && (
                <SOSModal onClose={() => setActiveTool(null)} />
              )}
              {activeTool === 'CUSTOM' && activeStrategy && (
                <div className="p-4 space-y-4">
                  <h3 className="text-lg font-bold text-slate-800">{activeStrategy.title}</h3>
                  <div className="p-4 rounded-2xl bg-slate-50 border border-slate-200 text-xs text-slate-700 leading-relaxed whitespace-pre-line">
                    {activeStrategy.instructions}
                  </div>
                  <button
                    onClick={handleToolCompleted}
                    className="w-full py-3 bg-teal-600 hover:bg-teal-700 text-white rounded-xl text-xs font-bold shadow-md shadow-teal-600/20"
                  >
                    I Completed This Practice (Log Rating)
                  </button>
                </div>
              )}
            </div>
          </div>
        </div>
      )}

      {/* Post-Exercise Stress Rating Feedback Modal */}
      {showRatingModal && (
        <div className="fixed inset-0 z-50 bg-slate-900/70 backdrop-blur-sm flex items-center justify-center p-4">
          <div className="bg-white rounded-3xl max-w-md w-full p-6 space-y-5 shadow-2xl animate-in zoom-in-95 duration-200">
            <div className="text-center">
              <div className="w-12 h-12 rounded-2xl bg-emerald-100 text-emerald-700 flex items-center justify-center mx-auto mb-2">
                <CheckCircle2 className="w-6 h-6" />
              </div>
              <h3 className="text-base font-bold text-slate-800">Exercise Completed!</h3>
              <p className="text-xs text-slate-500">Rate your stress level before vs. now to quantify relief</p>
            </div>

            {/* Pre-Stress Rating */}
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">
                Stress BEFORE exercise (1 = Calm, 10 = Severe): <strong className="text-teal-700">{preRating}</strong>
              </label>
              <input
                type="range"
                min="1"
                max="10"
                value={preRating}
                onChange={(e) => setPreRating(e.target.value)}
                className="w-full accent-teal-600"
              />
            </div>

            {/* Post-Stress Rating */}
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">
                Stress AFTER exercise (1 = Calm, 10 = Severe): <strong className="text-teal-700">{postRating}</strong>
              </label>
              <input
                type="range"
                min="1"
                max="10"
                value={postRating}
                onChange={(e) => setPostRating(e.target.value)}
                className="w-full accent-teal-600"
              />
            </div>

            {/* Notes */}
            <div>
              <label className="block text-xs font-semibold text-slate-700 mb-1">
                Reflection / Notes (Optional):
              </label>
              <input
                type="text"
                value={feedbackNotes}
                onChange={(e) => setFeedbackNotes(e.target.value)}
                placeholder="e.g. My chest feels much more relaxed..."
                className="w-full text-xs p-2.5 rounded-xl border border-slate-200 focus:ring-2 focus:ring-teal-500"
              />
            </div>

            <div className="flex items-center space-x-2 pt-2">
              <button
                onClick={() => setShowRatingModal(false)}
                className="flex-1 py-2.5 bg-slate-100 hover:bg-slate-200 text-slate-700 rounded-xl text-xs font-bold"
              >
                Skip
              </button>
              <button
                onClick={handleSaveFeedback}
                disabled={isLogging}
                className="flex-1 py-2.5 bg-teal-600 hover:bg-teal-700 text-white rounded-xl text-xs font-bold shadow-md shadow-teal-600/20"
              >
                {isLogging ? 'Saving...' : 'Save & Update Dashboard'}
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
