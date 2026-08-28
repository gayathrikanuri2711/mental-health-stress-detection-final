import React, { useState, useEffect, useRef } from 'react';
import { Play, Pause, RotateCcw, CheckCircle, Wind, Sparkles } from 'lucide-react';
import confetti from 'canvas-confetti';

export default function BreathingExercise({ onComplete, toolType = 'BREATHING_478' }) {
  const [isActive, setIsActive] = useState(false);
  const [stage, setStage] = useState('Ready'); // 'Inhale', 'Hold', 'Exhale', 'Hold Empty'
  const [countdown, setCountdown] = useState(4);
  const [completedCycles, setCompletedCycles] = useState(0);
  const [selectedPattern, setSelectedPattern] = useState(toolType === 'BREATHING_478' ? '4-7-8' : 'box'); // '4-7-8' or 'box'
  const [totalSeconds, setTotalSeconds] = useState(0);

  const audioCtxRef = useRef(null);

  // Play gentle harmonic chime using Web Audio API
  const playTone = (freq = 440, type = 'sine') => {
    try {
      if (!audioCtxRef.current) {
        audioCtxRef.current = new (window.AudioContext || window.webkitAudioContext)();
      }
      const ctx = audioCtxRef.current;
      if (ctx.state === 'suspended') {
        ctx.resume();
      }
      const osc = ctx.createOscillator();
      const gain = ctx.createGain();
      osc.type = type;
      osc.frequency.setValueAtTime(freq, ctx.currentTime);

      gain.gain.setValueAtTime(0.01, ctx.currentTime);
      gain.gain.exponentialRampToValueAtTime(0.15, ctx.currentTime + 0.1);
      gain.gain.exponentialRampToValueAtTime(0.001, ctx.currentTime + 1.2);

      osc.connect(gain);
      gain.connect(ctx.destination);
      osc.start();
      osc.stop(ctx.currentTime + 1.3);
    } catch (e) {
      console.warn('Audio tone could not be played:', e);
    }
  };

  useEffect(() => {
    let timer = null;

    if (isActive) {
      timer = setInterval(() => {
        setTotalSeconds((prev) => prev + 1);

        setCountdown((prevCount) => {
          if (prevCount > 1) {
            return prevCount - 1;
          }

          // Transition to next stage
          if (selectedPattern === '4-7-8') {
            if (stage === 'Ready' || stage === 'Exhale') {
              setStage('Inhale');
              playTone(432); // Healing frequency
              return 4;
            } else if (stage === 'Inhale') {
              setStage('Hold');
              playTone(528);
              return 7;
            } else if (stage === 'Hold') {
              setStage('Exhale');
              playTone(396);
              setCompletedCycles((c) => c + 1);
              return 8;
            }
          } else {
            // Box Breathing: 4 - 4 - 4 - 4
            if (stage === 'Ready' || stage === 'Hold Empty') {
              setStage('Inhale');
              playTone(432);
              return 4;
            } else if (stage === 'Inhale') {
              setStage('Hold');
              playTone(528);
              return 4;
            } else if (stage === 'Hold') {
              setStage('Exhale');
              playTone(396);
              return 4;
            } else if (stage === 'Exhale') {
              setStage('Hold Empty');
              playTone(340);
              setCompletedCycles((c) => c + 1);
              return 4;
            }
          }
          return 4;
        });
      }, 1000);
    }

    return () => clearInterval(timer);
  }, [isActive, stage, selectedPattern]);

  const handleStart = () => {
    setIsActive(true);
    setStage('Inhale');
    setCountdown(4);
    playTone(432);
  };

  const handlePause = () => {
    setIsActive(false);
  };

  const handleReset = () => {
    setIsActive(false);
    setStage('Ready');
    setCountdown(4);
    setCompletedCycles(0);
    setTotalSeconds(0);
  };

  const handleFinish = () => {
    setIsActive(false);
    confetti({
      particleCount: 80,
      spread: 60,
      origin: { y: 0.6 },
    });
    if (onComplete) {
      onComplete({
        durationSeconds: totalSeconds,
        completedCycles,
      });
    }
  };

  // Determine circle scale and background styling based on breathing stage
  const getCircleClasses = () => {
    if (stage === 'Inhale') {
      return 'scale-125 bg-gradient-to-tr from-teal-400 to-emerald-400 shadow-2xl shadow-teal-400/50';
    } else if (stage === 'Hold' || stage === 'Hold Empty') {
      return 'scale-125 bg-gradient-to-tr from-indigo-500 to-purple-500 shadow-2xl shadow-indigo-500/50';
    } else if (stage === 'Exhale') {
      return 'scale-90 bg-gradient-to-tr from-cyan-500 to-blue-400 shadow-lg shadow-cyan-400/30';
    }
    return 'scale-100 bg-gradient-to-tr from-teal-500 to-indigo-500 shadow-lg shadow-teal-500/20';
  };

  return (
    <div className="bg-white rounded-3xl p-6 md:p-8 border border-slate-200/80 shadow-sm flex flex-col items-center text-center max-w-xl mx-auto">
      {/* Pattern Selector */}
      <div className="flex items-center space-x-2 bg-slate-100 p-1 rounded-xl mb-6 text-xs font-semibold">
        <button
          onClick={() => {
            setSelectedPattern('4-7-8');
            handleReset();
          }}
          className={`px-3.5 py-1.5 rounded-lg transition-all ${
            selectedPattern === '4-7-8'
              ? 'bg-white text-teal-800 shadow-xs'
              : 'text-slate-600 hover:text-slate-900'
          }`}
        >
          4-7-8 Parasympathetic
        </button>
        <button
          onClick={() => {
            setSelectedPattern('box');
            handleReset();
          }}
          className={`px-3.5 py-1.5 rounded-lg transition-all ${
            selectedPattern === 'box'
              ? 'bg-white text-indigo-800 shadow-xs'
              : 'text-slate-600 hover:text-slate-900'
          }`}
        >
          Box Breathing (4-4-4-4)
        </button>
      </div>

      {/* Pulsating Animated Breathing Circle */}
      <div className="relative my-8 flex items-center justify-center w-64 h-64">
        {/* Outer decorative pulse rings */}
        {isActive && (
          <div className="absolute inset-0 rounded-full border border-teal-200 animate-ping opacity-25"></div>
        )}

        {/* Main pulsating bubble */}
        <div
          className={`w-48 h-48 rounded-full flex flex-col items-center justify-center text-white transition-transform duration-1000 ease-in-out ${getCircleClasses()}`}
        >
          <Wind className="w-8 h-8 mb-1.5 opacity-90" />
          <span className="text-xl font-extrabold tracking-wide uppercase">
            {stage}
          </span>
          <span className="text-3xl font-black mt-1">
            {isActive ? `${countdown}s` : '—'}
          </span>
        </div>
      </div>

      {/* Cycle & Timing Stats */}
      <div className="flex items-center space-x-6 text-xs font-medium text-slate-500 mb-6">
        <div>
          Cycles Completed: <span className="font-bold text-slate-800">{completedCycles}</span>
        </div>
        <div>
          Elapsed Time: <span className="font-bold text-slate-800">{totalSeconds}s</span>
        </div>
      </div>

      {/* Action Controls */}
      <div className="flex items-center space-x-3">
        {!isActive ? (
          <button
            onClick={handleStart}
            className="flex items-center space-x-2 px-6 py-3 bg-teal-600 hover:bg-teal-700 text-white rounded-2xl font-bold shadow-md shadow-teal-600/25 transition-all hover:scale-105"
          >
            <Play className="w-4 h-4 fill-white" />
            <span>{totalSeconds > 0 ? 'Resume' : 'Begin Breathing'}</span>
          </button>
        ) : (
          <button
            onClick={handlePause}
            className="flex items-center space-x-2 px-6 py-3 bg-slate-800 hover:bg-slate-900 text-white rounded-2xl font-bold transition-all"
          >
            <Pause className="w-4 h-4" />
            <span>Pause</span>
          </button>
        )}

        <button
          onClick={handleReset}
          className="p-3 text-slate-500 hover:text-slate-800 hover:bg-slate-100 rounded-2xl transition-colors border border-slate-200"
          title="Reset"
        >
          <RotateCcw className="w-4 h-4" />
        </button>

        {completedCycles > 0 && (
          <button
            onClick={handleFinish}
            className="flex items-center space-x-1.5 px-4 py-3 bg-emerald-50 hover:bg-emerald-100 text-emerald-800 border border-emerald-300 rounded-2xl font-bold text-xs transition-colors"
          >
            <CheckCircle className="w-4 h-4 text-emerald-600" />
            <span>Finish & Log</span>
          </button>
        )}
      </div>
    </div>
  );
}
