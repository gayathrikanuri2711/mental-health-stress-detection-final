import React, { useState, useEffect } from 'react';
import { assessmentApi } from '../api/assessmentApi';
import { useAuth } from '../context/AuthContext';
import { useNavigate } from 'react-router-dom';
import {
  ClipboardList,
  CheckCircle,
  ArrowRight,
  ArrowLeft,
  Sparkles,
  ShieldCheck,
  Heart,
  Moon,
  Briefcase,
  Activity,
  Layers
} from 'lucide-react';
import confetti from 'canvas-confetti';

const PSS_QUESTIONS = [
  "1. How often have you been upset because of something that happened unexpectedly?",
  "2. How often have you felt unable to control the important things in your life?",
  "3. How often have you felt nervous and stressed?",
  "4. How often have you felt confident about your ability to handle your personal problems?",
  "5. How often have you felt that things were going your way?",
  "6. How often have you found that you could not cope with all the things that you had to do?",
  "7. How often have you been able to control irritations in your life?",
  "8. How often have you felt that you were on top of things?",
  "9. How often have you been angered because of things that happened that were outside of your control?",
  "10. How often have you felt difficulties were piling up so high that you could not overcome them?",
];

const GAD_QUESTIONS = [
  "1. Feeling nervous, anxious, or on edge?",
  "2. Not being able to stop or control worrying?",
  "3. Worrying too much about different things?",
  "4. Trouble relaxing?",
  "5. Being so restless that it's hard to sit still?",
  "6. Becoming easily annoyed or irritable?",
  "7. Feeling afraid as if something awful might happen?",
];

const TRIGGER_OPTIONS = [
  "Workload & Deadlines",
  "Sleep & Insomnia",
  "Academic & Exams",
  "Relationships & Family",
  "Financial Pressures",
  "Health & Physical Fatigue",
  "Social Anxiety",
];

export default function Questionnaire() {
  const { user, refreshUser } = useAuth();
  const navigate = useNavigate();

  const [step, setStep] = useState(1); // 1: PSS, 2: GAD, 3: Lifestyle, 4: Report
  const [pssAnswers, setPssAnswers] = useState(Array(10).fill(2));
  const [gadAnswers, setGadAnswers] = useState(Array(7).fill(1));
  const [sleepHours, setSleepHours] = useState(7.0);
  const [exerciseFrequency, setExerciseFrequency] = useState('REGULAR');
  const [workHours, setWorkHours] = useState(40.0);
  const [selectedTriggers, setSelectedTriggers] = useState(['Workload & Deadlines']);

  const [isSubmitting, setIsSubmitting] = useState(false);
  const [report, setReport] = useState(null);

  useEffect(() => {
    // If user already has baseline, fetch latest report
    if (user?.hasCompletedBaseline) {
      loadLatestReport();
    }
  }, [user]);

  const loadLatestReport = async () => {
    try {
      const data = await assessmentApi.getLatestReport();
      if (data) {
        setReport(data);
        setStep(4);
      }
    } catch (err) {
      console.error('Failed to fetch report:', err);
    }
  };

  const handlePssChange = (index, value) => {
    const updated = [...pssAnswers];
    updated[index] = value;
    setPssAnswers(updated);
  };

  const handleGadChange = (index, value) => {
    const updated = [...gadAnswers];
    updated[index] = value;
    setGadAnswers(updated);
  };

  const toggleTrigger = (trigger) => {
    setSelectedTriggers((prev) =>
      prev.includes(trigger) ? prev.filter((t) => t !== trigger) : [...prev, trigger]
    );
  };

  const handleSubmit = async () => {
    setIsSubmitting(true);
    try {
      const result = await assessmentApi.submitAssessment({
        pssAnswers,
        gadAnswers,
        sleepHours: parseFloat(sleepHours),
        exerciseFrequency,
        workHours: parseFloat(workHours),
        primaryTriggers: selectedTriggers,
      });

      setReport(result);
      setStep(4);
      await refreshUser();

      confetti({
        particleCount: 90,
        spread: 70,
        origin: { y: 0.6 },
      });
    } catch (err) {
      console.error('Failed to submit baseline questionnaire:', err);
    } finally {
      setIsSubmitting(false);
    }
  };

  return (
    <div className="max-w-3xl mx-auto space-y-6 animate-in fade-in duration-300">
      {/* Header Banner */}
      <div className="bg-gradient-to-r from-indigo-700 to-teal-700 rounded-3xl p-6 md:p-8 text-white shadow-lg">
        <div className="flex items-center space-x-2 text-indigo-200 text-xs font-bold uppercase tracking-wider mb-1.5">
          <ClipboardList className="w-4 h-4" />
          <span>Mode 2 • Psychological Baseline Assessment</span>
        </div>
        <h1 className="text-2xl font-extrabold tracking-tight">
          Baseline Stress & Resilience Profiler
        </h1>
        <p className="text-xs text-indigo-100 mt-1 max-w-xl">
          Based on the Perceived Stress Scale (PSS-10) and GAD-7 clinical frameworks to calibrate your personalized companion.
        </p>

        {/* Step Progress Indicators */}
        <div className="flex items-center space-x-2 mt-6">
          {[
            { num: 1, label: 'Perceived Stress (PSS-10)' },
            { num: 2, label: 'Anxiety Spectrum (GAD-7)' },
            { num: 3, label: 'Lifestyle & Triggers' },
            { num: 4, label: 'Analysis Report' },
          ].map((s) => (
            <div key={s.num} className="flex-1">
              <div
                className={`h-2 rounded-full transition-all ${
                  step >= s.num ? 'bg-white' : 'bg-white/30'
                }`}
              ></div>
              <span className="text-[10px] text-white/80 mt-1 block font-semibold truncate">
                {s.num}. {s.label}
              </span>
            </div>
          ))}
        </div>
      </div>

      {/* Step 1: PSS-10 */}
      {step === 1 && (
        <div className="bg-white rounded-3xl p-6 md:p-8 border border-slate-200/80 shadow-sm space-y-6">
          <div className="border-b border-slate-100 pb-3">
            <h2 className="text-base font-bold text-slate-800">
              Section 1: Perceived Stress Scale (PSS-10)
            </h2>
            <p className="text-xs text-slate-500">
              In the last month, how often have you felt the following?
            </p>
          </div>

          <div className="space-y-6">
            {PSS_QUESTIONS.map((q, idx) => (
              <div key={idx} className="space-y-2">
                <p className="text-xs font-bold text-slate-700">{q}</p>
                <div className="grid grid-cols-5 gap-1.5 text-center">
                  {[
                    { val: 0, label: 'Never' },
                    { val: 1, label: 'Almost Never' },
                    { val: 2, label: 'Sometimes' },
                    { val: 3, label: 'Fairly Often' },
                    { val: 4, label: 'Very Often' },
                  ].map((opt) => (
                    <button
                      key={opt.val}
                      type="button"
                      onClick={() => handlePssChange(idx, opt.val)}
                      className={`p-2.5 rounded-xl border text-xs font-semibold transition-all ${
                        pssAnswers[idx] === opt.val
                          ? 'bg-teal-600 text-white border-teal-600 shadow-sm scale-102'
                          : 'bg-slate-50 border-slate-200 text-slate-600 hover:bg-slate-100'
                      }`}
                    >
                      <span className="block text-[10px] sm:text-xs">{opt.label}</span>
                    </button>
                  ))}
                </div>
              </div>
            ))}
          </div>

          <div className="flex justify-end pt-4 border-t border-slate-100">
            <button
              onClick={() => setStep(2)}
              className="flex items-center space-x-2 px-6 py-2.5 bg-teal-600 hover:bg-teal-700 text-white rounded-xl text-xs font-bold shadow-md shadow-teal-600/20"
            >
              <span>Continue to Section 2</span>
              <ArrowRight className="w-4 h-4" />
            </button>
          </div>
        </div>
      )}

      {/* Step 2: GAD-7 */}
      {step === 2 && (
        <div className="bg-white rounded-3xl p-6 md:p-8 border border-slate-200/80 shadow-sm space-y-6">
          <div className="border-b border-slate-100 pb-3">
            <h2 className="text-base font-bold text-slate-800">
              Section 2: Generalized Anxiety Symptoms (GAD-7)
            </h2>
            <p className="text-xs text-slate-500">
              Over the last 2 weeks, how often have you been bothered by the following problems?
            </p>
          </div>

          <div className="space-y-6">
            {GAD_QUESTIONS.map((q, idx) => (
              <div key={idx} className="space-y-2">
                <p className="text-xs font-bold text-slate-700">{q}</p>
                <div className="grid grid-cols-4 gap-2 text-center">
                  {[
                    { val: 0, label: 'Not at all' },
                    { val: 1, label: 'Several days' },
                    { val: 2, label: 'Over half the days' },
                    { val: 3, label: 'Nearly every day' },
                  ].map((opt) => (
                    <button
                      key={opt.val}
                      type="button"
                      onClick={() => handleGadChange(idx, opt.val)}
                      className={`p-2.5 rounded-xl border text-xs font-semibold transition-all ${
                        gadAnswers[idx] === opt.val
                          ? 'bg-indigo-600 text-white border-indigo-600 shadow-sm'
                          : 'bg-slate-50 border-slate-200 text-slate-600 hover:bg-slate-100'
                      }`}
                    >
                      <span className="block text-[10px] sm:text-xs">{opt.label}</span>
                    </button>
                  ))}
                </div>
              </div>
            ))}
          </div>

          <div className="flex justify-between pt-4 border-t border-slate-100">
            <button
              onClick={() => setStep(1)}
              className="flex items-center space-x-1.5 px-4 py-2 text-xs font-semibold text-slate-600 hover:text-slate-900"
            >
              <ArrowLeft className="w-4 h-4" />
              <span>Back</span>
            </button>
            <button
              onClick={() => setStep(3)}
              className="flex items-center space-x-2 px-6 py-2.5 bg-indigo-600 hover:bg-indigo-700 text-white rounded-xl text-xs font-bold shadow-md shadow-indigo-600/20"
            >
              <span>Continue to Lifestyle</span>
              <ArrowRight className="w-4 h-4" />
            </button>
          </div>
        </div>
      )}

      {/* Step 3: Lifestyle & Stress Triggers */}
      {step === 3 && (
        <div className="bg-white rounded-3xl p-6 md:p-8 border border-slate-200/80 shadow-sm space-y-6">
          <div className="border-b border-slate-100 pb-3">
            <h2 className="text-base font-bold text-slate-800">
              Section 3: Lifestyle & Somatic Indicators
            </h2>
            <p className="text-xs text-slate-500">
              Your sleep, movement, and workload provide vital somatic context for your resilience.
            </p>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
            {/* Sleep Hours */}
            <div className="p-4 rounded-2xl bg-slate-50 border border-slate-200 space-y-2">
              <div className="flex items-center space-x-2 text-slate-700 font-bold text-xs">
                <Moon className="w-4 h-4 text-indigo-600" />
                <span>Daily Sleep Duration</span>
              </div>
              <div className="flex items-center space-x-2">
                <input
                  type="number"
                  step="0.5"
                  min="2"
                  max="14"
                  value={sleepHours}
                  onChange={(e) => setSleepHours(e.target.value)}
                  className="w-20 p-2 text-sm font-bold bg-white border border-slate-200 rounded-xl focus:ring-2 focus:ring-teal-500"
                />
                <span className="text-xs text-slate-500">hours / night</span>
              </div>
            </div>

            {/* Work Hours */}
            <div className="p-4 rounded-2xl bg-slate-50 border border-slate-200 space-y-2">
              <div className="flex items-center space-x-2 text-slate-700 font-bold text-xs">
                <Briefcase className="w-4 h-4 text-teal-600" />
                <span>Weekly Work / Study</span>
              </div>
              <div className="flex items-center space-x-2">
                <input
                  type="number"
                  step="1"
                  min="0"
                  max="100"
                  value={workHours}
                  onChange={(e) => setWorkHours(e.target.value)}
                  className="w-20 p-2 text-sm font-bold bg-white border border-slate-200 rounded-xl focus:ring-2 focus:ring-teal-500"
                />
                <span className="text-xs text-slate-500">hours / week</span>
              </div>
            </div>

            {/* Exercise Frequency */}
            <div className="p-4 rounded-2xl bg-slate-50 border border-slate-200 space-y-2">
              <div className="flex items-center space-x-2 text-slate-700 font-bold text-xs">
                <Activity className="w-4 h-4 text-emerald-600" />
                <span>Physical Movement</span>
              </div>
              <select
                value={exerciseFrequency}
                onChange={(e) => setExerciseFrequency(e.target.value)}
                className="w-full p-2 text-xs font-semibold bg-white border border-slate-200 rounded-xl focus:ring-2 focus:ring-teal-500"
              >
                <option value="NONE">Sedentary / Rare</option>
                <option value="OCCASIONAL">1-2 days / week</option>
                <option value="REGULAR">3-4 days / week</option>
                <option value="DAILY">Daily active routine</option>
              </select>
            </div>
          </div>

          {/* Primary Stress Triggers Multi-select */}
          <div>
            <label className="block text-xs font-bold text-slate-700 mb-2">
              Select Your Primary Stress Triggers:
            </label>
            <div className="flex flex-wrap gap-2">
              {TRIGGER_OPTIONS.map((t) => {
                const isSelected = selectedTriggers.includes(t);
                return (
                  <button
                    key={t}
                    type="button"
                    onClick={() => toggleTrigger(t)}
                    className={`px-3.5 py-2 rounded-xl text-xs font-semibold border transition-all ${
                      isSelected
                        ? 'bg-teal-600 text-white border-teal-600 shadow-xs'
                        : 'bg-slate-50 text-slate-600 border-slate-200 hover:bg-slate-100'
                    }`}
                  >
                    {isSelected ? `✓ ${t}` : t}
                  </button>
                );
              })}
            </div>
          </div>

          <div className="flex justify-between pt-4 border-t border-slate-100">
            <button
              onClick={() => setStep(2)}
              className="flex items-center space-x-1.5 px-4 py-2 text-xs font-semibold text-slate-600 hover:text-slate-900"
            >
              <ArrowLeft className="w-4 h-4" />
              <span>Back</span>
            </button>
            <button
              onClick={handleSubmit}
              disabled={isSubmitting}
              className="flex items-center space-x-2 px-8 py-3 bg-gradient-to-r from-teal-600 to-indigo-600 hover:from-teal-700 hover:to-indigo-700 text-white rounded-xl text-xs font-bold shadow-lg shadow-teal-600/25 disabled:opacity-50"
            >
              <span>{isSubmitting ? 'Calculating Baseline...' : 'Generate Baseline Report'}</span>
              <Sparkles className="w-4 h-4" />
            </button>
          </div>
        </div>
      )}

      {/* Step 4: Baseline Report & Insights */}
      {step === 4 && report && (
        <div className="bg-white rounded-3xl p-6 md:p-8 border border-slate-200/80 shadow-sm space-y-6">
          <div className="flex items-center justify-between border-b border-slate-100 pb-4">
            <div>
              <span className="text-[10px] font-bold uppercase tracking-wider text-teal-600">
                Psychological Analysis Complete
              </span>
              <h2 className="text-xl font-extrabold text-slate-800">Your Baseline Wellness Profile</h2>
            </div>
            <button
              onClick={() => setStep(1)}
              className="text-xs font-bold text-indigo-600 hover:text-indigo-800 underline"
            >
              Retake Assessment
            </button>
          </div>

          {/* Metric Overview Gauges */}
          <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
            <div className="p-5 rounded-2xl bg-teal-50/70 border border-teal-200 text-center">
              <span className="text-xs font-bold text-teal-800 uppercase block">
                Baseline Stress Score
              </span>
              <div className="text-4xl font-black text-teal-900 my-1">{report.totalScore}%</div>
              <span className="text-xs font-bold px-2.5 py-0.5 rounded-full bg-white text-teal-800 shadow-2xs">
                {report.stressCategory} STRESS
              </span>
            </div>

            <div className="p-5 rounded-2xl bg-indigo-50/70 border border-indigo-200 text-center">
              <span className="text-xs font-bold text-indigo-800 uppercase block">
                Resilience Index
              </span>
              <div className="text-4xl font-black text-indigo-900 my-1">
                {report.resilienceScore}%
              </div>
              <span className="text-xs font-bold text-indigo-700">Adaptive Coping Capacity</span>
            </div>

            <div className="p-5 rounded-2xl bg-slate-50 border border-slate-200 text-center flex flex-col justify-center">
              <div className="text-xs text-slate-600 font-semibold mb-1">
                PSS-10: <strong className="text-slate-800">{report.pssScore}/40</strong> ({report.pssInterpretation})
              </div>
              <div className="text-xs text-slate-600 font-semibold">
                GAD-7: <strong className="text-slate-800">{report.gadScore}/21</strong> ({report.gadInterpretation})
              </div>
            </div>
          </div>

          {/* Vulnerability & Lifestyle Notes */}
          <div className="p-4 rounded-2xl bg-slate-50 border border-slate-200/80 space-y-1">
            <h4 className="text-xs font-bold text-slate-700">Vulnerability Assessment:</h4>
            <p className="text-xs text-slate-600 leading-relaxed">{report.vulnerabilityNotes}</p>
          </div>

          {/* Key Recommendations */}
          <div>
            <h4 className="text-xs font-bold text-slate-800 mb-3 flex items-center space-x-1.5">
              <Sparkles className="w-4 h-4 text-teal-600" />
              <span>Tailored Action Plan:</span>
            </h4>
            <div className="space-y-2">
              {report.personalizedKeyRecommendations?.map((rec, idx) => (
                <div
                  key={idx}
                  className="p-3 rounded-xl bg-teal-50/40 border border-teal-100 text-xs text-slate-700 flex items-start space-x-2"
                >
                  <CheckCircle className="w-4 h-4 text-teal-600 mt-0.5 flex-shrink-0" />
                  <span>{rec}</span>
                </div>
              ))}
            </div>
          </div>

          {/* Quick Actions to Mode 1 and Mode 3 */}
          <div className="flex flex-col sm:flex-row gap-3 pt-4 border-t border-slate-100">
            <button
              onClick={() => navigate('/chat')}
              className="flex-1 py-3 px-4 bg-teal-600 hover:bg-teal-700 text-white rounded-xl text-xs font-bold shadow-md shadow-teal-600/20 text-center"
            >
              Begin Mode 1 Companion Check-in →
            </button>
            <button
              onClick={() => navigate('/suggestions')}
              className="flex-1 py-3 px-4 bg-indigo-600 hover:bg-indigo-700 text-white rounded-xl text-xs font-bold shadow-md shadow-indigo-600/20 text-center"
            >
              Explore Mode 3 Coping Hub →
            </button>
          </div>
        </div>
      )}
    </div>
  );
}
