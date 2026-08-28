import React, { useState } from 'react';
import { Eye, Hand, Volume2, Sparkles, Smile, CheckCircle, ArrowRight, ArrowLeft } from 'lucide-react';
import confetti from 'canvas-confetti';

const STEPS = [
  {
    step: 5,
    title: '5 Things You Can SEE',
    icon: Eye,
    color: 'emerald',
    description: 'Look around your room or space. Notice 5 distinct visual details (a color, light reflection, shadow, texture, or small object).',
    placeholder: 'e.g., green leaves outside, sunlight pattern on the desk, wooden grain...',
  },
  {
    step: 4,
    title: '4 Things You Can TOUCH',
    icon: Hand,
    color: 'indigo',
    description: 'Notice physical sensations against your skin. Touch 4 items (your clothes, the cool desk, feet on the floor, your phone casing).',
    placeholder: 'e.g., softness of my shirt, cool surface of my desk, carpet texture...',
  },
  {
    step: 3,
    title: '3 Things You Can HEAR',
    icon: Volume2,
    color: 'cyan',
    description: 'Tune your auditory attention. Listen for 3 subtle ambient sounds in your environment or in the distance.',
    placeholder: 'e.g., gentle fan hum, birds chirping outside, car passing by...',
  },
  {
    step: 2,
    title: '2 Things You Can SMELL',
    icon: Sparkles,
    color: 'amber',
    description: 'Inhale gently through your nose. Notice 2 aromas around you (fresh air, coffee, lotion, or rain).',
    placeholder: 'e.g., coffee aroma, fresh breeze from the window...',
  },
  {
    step: 1,
    title: '1 Thing You Can TASTE',
    icon: Smile,
    color: 'rose',
    description: 'Notice the lingering taste in your mouth, take a sip of cool water, or notice your tongue resting gently on the roof of your mouth.',
    placeholder: 'e.g., taste of peppermint tea, cool clean water...',
  },
];

export default function GroundingExercise({ onComplete }) {
  const [currentStepIndex, setCurrentStepIndex] = useState(0);
  const [inputs, setInputs] = useState(['', '', '', '', '']);
  const [isCompleted, setIsCompleted] = useState(false);

  const current = STEPS[currentStepIndex];
  const StepIcon = current.icon;

  const handleNext = () => {
    if (currentStepIndex < STEPS.length - 1) {
      setCurrentStepIndex((prev) => prev + 1);
    } else {
      setIsCompleted(true);
      confetti({
        particleCount: 100,
        spread: 70,
        origin: { y: 0.6 },
      });
      if (onComplete) {
        onComplete({
          durationSeconds: 180,
          notes: inputs.filter(Boolean).join(' | '),
        });
      }
    }
  };

  const handlePrev = () => {
    if (currentStepIndex > 0) {
      setCurrentStepIndex((prev) => prev - 1);
    }
  };

  return (
    <div className="bg-white rounded-3xl p-6 md:p-8 border border-slate-200/80 shadow-sm max-w-xl mx-auto">
      {/* Step Progress Pills */}
      <div className="flex items-center justify-between mb-6">
        {STEPS.map((s, idx) => (
          <div
            key={s.step}
            className={`flex items-center justify-center w-9 h-9 rounded-xl font-bold text-xs transition-all ${
              idx === currentStepIndex
                ? 'bg-indigo-600 text-white shadow-md shadow-indigo-600/30 scale-110'
                : idx < currentStepIndex
                ? 'bg-emerald-100 text-emerald-800'
                : 'bg-slate-100 text-slate-400'
            }`}
          >
            {idx < currentStepIndex ? '✓' : s.step}
          </div>
        ))}
      </div>

      {!isCompleted ? (
        <div>
          {/* Step Icon & Title */}
          <div className="flex items-center space-x-3 mb-3">
            <div className="w-12 h-12 rounded-2xl bg-indigo-50 border border-indigo-100 text-indigo-700 flex items-center justify-center">
              <StepIcon className="w-6 h-6" />
            </div>
            <div>
              <span className="text-[11px] font-bold text-indigo-600 uppercase tracking-wider">
                Sensory Anchor {5 - currentStepIndex} of 5
              </span>
              <h3 className="text-lg font-bold text-slate-800">{current.title}</h3>
            </div>
          </div>

          <p className="text-xs text-slate-600 leading-relaxed mb-4">
            {current.description}
          </p>

          {/* Optional Observation Reflection Box */}
          <div className="mb-6">
            <label className="block text-xs font-semibold text-slate-700 mb-1.5">
              Your Observation (Optional note):
            </label>
            <textarea
              rows="2"
              value={inputs[currentStepIndex]}
              onChange={(e) => {
                const newInputs = [...inputs];
                newInputs[currentStepIndex] = e.target.value;
                setInputs(newInputs);
              }}
              placeholder={current.placeholder}
              className="w-full text-xs p-3 rounded-xl border border-slate-200 focus:outline-none focus:ring-2 focus:ring-indigo-500/20 focus:border-indigo-500 transition-all resize-none"
            />
          </div>

          {/* Nav Controls */}
          <div className="flex items-center justify-between pt-2 border-t border-slate-100">
            <button
              onClick={handlePrev}
              disabled={currentStepIndex === 0}
              className="flex items-center space-x-1.5 px-4 py-2 rounded-xl text-xs font-semibold text-slate-600 hover:text-slate-900 disabled:opacity-40 disabled:hover:text-slate-600"
            >
              <ArrowLeft className="w-4 h-4" />
              <span>Previous</span>
            </button>

            <button
              onClick={handleNext}
              className="flex items-center space-x-2 px-6 py-2.5 bg-indigo-600 hover:bg-indigo-700 text-white rounded-xl text-xs font-bold shadow-md shadow-indigo-600/20 transition-transform hover:scale-105"
            >
              <span>{currentStepIndex === STEPS.length - 1 ? 'Complete Grounding' : 'Next Sense'}</span>
              <ArrowRight className="w-4 h-4" />
            </button>
          </div>
        </div>
      ) : (
        <div className="text-center py-6">
          <div className="w-16 h-16 rounded-3xl bg-emerald-100 text-emerald-600 flex items-center justify-center mx-auto mb-4">
            <CheckCircle className="w-8 h-8" />
          </div>
          <h3 className="text-xl font-bold text-slate-800 mb-2">
            You Are Present & Grounded
          </h3>
          <p className="text-xs text-slate-600 max-w-md mx-auto mb-6 leading-relaxed">
            By connecting with your physical senses, you have signaled safety to your amygdala and calmed your autonomic nervous system.
          </p>
          <button
            onClick={() => {
              setIsCompleted(false);
              setCurrentStepIndex(0);
            }}
            className="px-6 py-2.5 bg-slate-800 hover:bg-slate-900 text-white rounded-xl text-xs font-bold transition-all"
          >
            Practice Again
          </button>
        </div>
      )}
    </div>
  );
}
