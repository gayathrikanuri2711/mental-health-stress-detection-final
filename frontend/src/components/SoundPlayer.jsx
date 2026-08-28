import React, { useState, useEffect, useRef } from 'react';
import { Volume2, VolumeX, Play, Pause, CloudRain, Waves, Trees, Wind } from 'lucide-react';

const SOUNDSCAPES = [
  { id: 'rain', name: 'Gentle Rainfall', icon: CloudRain, color: 'teal', desc: 'Soft continuous rain on leaves' },
  { id: 'ocean', name: 'Ocean Waves', icon: Waves, color: 'indigo', desc: 'Rhythmic tidal surge and retreat' },
  { id: 'forest', name: 'Whispering Forest', icon: Trees, color: 'emerald', desc: 'Breeze rustling through pines' },
  { id: 'whitenoise', name: 'Calming White Noise', icon: Wind, color: 'slate', desc: 'Broadband soothing background blanket' },
];

export default function SoundPlayer() {
  const [isPlaying, setIsPlaying] = useState(false);
  const [currentSound, setCurrentSound] = useState('rain');
  const [volume, setVolume] = useState(0.5);

  const audioCtxRef = useRef(null);
  const gainNodeRef = useRef(null);
  const sourceNodeRef = useRef(null);
  const timerRef = useRef(null);

  const startSynthesis = (type) => {
    stopSynthesis();

    try {
      const AudioCtx = window.AudioContext || window.webkitAudioContext;
      const ctx = new AudioCtx();
      audioCtxRef.current = ctx;

      const bufferSize = ctx.sampleRate * 4;
      const buffer = ctx.createBuffer(1, bufferSize, ctx.sampleRate);
      const output = buffer.getChannelData(0);

      // Procedural White/Pink Noise generation
      let b0 = 0, b1 = 0, b2 = 0, b3 = 0, b4 = 0, b5 = 0, b6 = 0;
      for (let i = 0; i < bufferSize; i++) {
        const white = Math.random() * 2 - 1;
        if (type === 'rain' || type === 'ocean') {
          // Pink noise filter algorithm
          b0 = 0.99886 * b0 + white * 0.0555179;
          b1 = 0.99332 * b1 + white * 0.0750759;
          b2 = 0.96900 * b2 + white * 0.1538520;
          b3 = 0.86650 * b3 + white * 0.3104856;
          b4 = 0.55000 * b4 + white * 0.5329522;
          b5 = -0.7616 * b5 - white * 0.0168980;
          output[i] = (b0 + b1 + b2 + b3 + b4 + b5 + b6 + white * 0.5362) * 0.11;
          b6 = white * 0.115926;
        } else {
          output[i] = white * 0.15;
        }
      }

      const whiteNoiseSource = ctx.createBufferSource();
      whiteNoiseSource.buffer = buffer;
      whiteNoiseSource.loop = true;
      sourceNodeRef.current = whiteNoiseSource;

      // Filter modulation for specific atmospheres
      const filter = ctx.createBiquadFilter();
      if (type === 'rain') {
        filter.type = 'lowpass';
        filter.frequency.setValueAtTime(800, ctx.currentTime);
      } else if (type === 'ocean') {
        filter.type = 'bandpass';
        filter.frequency.setValueAtTime(400, ctx.currentTime);
        filter.Q.setValueAtTime(3, ctx.currentTime);
      } else if (type === 'forest') {
        filter.type = 'lowpass';
        filter.frequency.setValueAtTime(1400, ctx.currentTime);
      } else {
        filter.type = 'lowpass';
        filter.frequency.setValueAtTime(3000, ctx.currentTime);
      }

      // Master Gain
      const masterGain = ctx.createGain();
      masterGain.gain.setValueAtTime(volume, ctx.currentTime);
      gainNodeRef.current = masterGain;

      whiteNoiseSource.connect(filter);
      filter.connect(masterGain);
      masterGain.connect(ctx.destination);

      whiteNoiseSource.start();

      // For Ocean: Periodic frequency wave modulation
      if (type === 'ocean') {
        timerRef.current = setInterval(() => {
          if (ctx.state === 'running') {
            const time = ctx.currentTime;
            filter.frequency.exponentialRampToValueAtTime(800, time + 2);
            filter.frequency.exponentialRampToValueAtTime(250, time + 5);
          }
        }, 5000);
      }
    } catch (err) {
      console.warn('Audio synthesis error:', err);
    }
  };

  const stopSynthesis = () => {
    if (timerRef.current) {
      clearInterval(timerRef.current);
      timerRef.current = null;
    }
    if (sourceNodeRef.current) {
      try {
        sourceNodeRef.current.stop();
        sourceNodeRef.current.disconnect();
      } catch (e) {}
      sourceNodeRef.current = null;
    }
    if (audioCtxRef.current) {
      try {
        audioCtxRef.current.close();
      } catch (e) {}
      audioCtxRef.current = null;
    }
  };

  const togglePlay = () => {
    if (isPlaying) {
      stopSynthesis();
      setIsPlaying(false);
    } else {
      startSynthesis(currentSound);
      setIsPlaying(true);
    }
  };

  const changeSound = (id) => {
    setCurrentSound(id);
    if (isPlaying) {
      startSynthesis(id);
    }
  };

  const handleVolumeChange = (e) => {
    const val = parseFloat(e.target.value);
    setVolume(val);
    if (gainNodeRef.current && audioCtxRef.current) {
      gainNodeRef.current.gain.setValueAtTime(val, audioCtxRef.current.currentTime);
    }
  };

  useEffect(() => {
    return () => {
      stopSynthesis();
    };
  }, []);

  return (
    <div className="bg-white rounded-3xl p-6 border border-slate-200/80 shadow-sm max-w-xl mx-auto">
      <div className="flex items-center justify-between mb-4">
        <div>
          <h3 className="text-sm font-bold text-slate-800">Mindful Ambient Soundscapes</h3>
          <p className="text-[11px] text-slate-500">Procedurally synthesized acoustics to soothe cortical arousal</p>
        </div>
        <button
          onClick={togglePlay}
          className={`flex items-center space-x-1.5 px-4 py-2 rounded-xl text-xs font-bold transition-all ${
            isPlaying
              ? 'bg-rose-500 text-white shadow-md shadow-rose-500/20'
              : 'bg-teal-600 text-white shadow-md shadow-teal-600/20 hover:bg-teal-700'
          }`}
        >
          {isPlaying ? <Pause className="w-3.5 h-3.5" /> : <Play className="w-3.5 h-3.5 fill-white" />}
          <span>{isPlaying ? 'Pause Audio' : 'Play Soundscape'}</span>
        </button>
      </div>

      {/* Sound Selection Grid */}
      <div className="grid grid-cols-2 gap-2.5 mb-5">
        {SOUNDSCAPES.map((sound) => {
          const Icon = sound.icon;
          const isSelected = currentSound === sound.id;
          return (
            <button
              key={sound.id}
              onClick={() => changeSound(sound.id)}
              className={`p-3 rounded-2xl text-left border transition-all flex items-start space-x-2.5 ${
                isSelected
                  ? 'bg-teal-50/70 border-teal-300 ring-2 ring-teal-500/20'
                  : 'bg-slate-50/60 border-slate-200/80 hover:bg-slate-100/70'
              }`}
            >
              <div
                className={`p-2 rounded-xl mt-0.5 ${
                  isSelected ? 'bg-teal-600 text-white' : 'bg-white text-slate-600 border border-slate-200'
                }`}
              >
                <Icon className="w-4 h-4" />
              </div>
              <div>
                <span className={`text-xs font-bold block ${isSelected ? 'text-teal-900' : 'text-slate-700'}`}>
                  {sound.name}
                </span>
                <span className="text-[10px] text-slate-500 line-clamp-1">{sound.desc}</span>
              </div>
            </button>
          );
        })}
      </div>

      {/* Volume Slider */}
      <div className="flex items-center space-x-3 pt-2 border-t border-slate-100">
        <Volume2 className="w-4 h-4 text-slate-400" />
        <input
          type="range"
          min="0"
          max="1"
          step="0.05"
          value={volume}
          onChange={handleVolumeChange}
          className="flex-1 accent-teal-600 h-1.5 bg-slate-200 rounded-lg cursor-pointer"
        />
        <span className="text-[11px] font-semibold text-slate-500 w-8 text-right">
          {Math.round(volume * 100)}%
        </span>
      </div>
    </div>
  );
}
