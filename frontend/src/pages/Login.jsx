import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { Heart, Lock, User, ArrowRight, Sparkles, ShieldCheck } from 'lucide-react';

export default function Login() {
  const [username, setUsername] = useState('alex');
  const [password, setPassword] = useState('password123');
  const [error, setError] = useState('');
  const [isLoading, setIsLoading] = useState(false);

  const { login } = useAuth();
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setIsLoading(true);

    try {
      await login({ username, password });
      navigate('/dashboard');
    } catch (err) {
      setError(err.response?.data?.message || 'Invalid username or password');
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center p-4 bg-gradient-to-br from-slate-900 via-teal-950 to-indigo-950">
      <div className="max-w-md w-full glass-panel-dark rounded-3xl p-8 border border-slate-700/60 shadow-2xl relative overflow-hidden">
        {/* Background ambient glow */}
        <div className="absolute -top-20 -right-20 w-48 h-48 bg-teal-500/20 rounded-full blur-3xl pointer-events-none"></div>
        <div className="absolute -bottom-20 -left-20 w-48 h-48 bg-indigo-500/20 rounded-full blur-3xl pointer-events-none"></div>

        {/* Brand Header */}
        <div className="text-center mb-8">
          <div className="w-14 h-14 rounded-2xl bg-gradient-to-tr from-teal-500 to-indigo-500 flex items-center justify-center text-white mx-auto mb-4 shadow-lg shadow-teal-500/30">
            <Heart className="w-7 h-7 fill-white/20" />
          </div>
          <h1 className="text-2xl font-extrabold text-white tracking-tight">
            Welcome to SereneMind
          </h1>
          <p className="text-xs text-slate-300 mt-1.5">
            AI-powered mental health stress detection & companion ecosystem
          </p>
        </div>

        {/* Error Alert */}
        {error && (
          <div className="mb-5 p-3.5 bg-rose-500/20 border border-rose-500/40 rounded-2xl text-xs text-rose-200">
            {error}
          </div>
        )}

        {/* Login Form */}
        <form onSubmit={handleSubmit} className="space-y-4">
          <div>
            <label className="block text-xs font-semibold text-slate-300 mb-1.5">
              Username or Email
            </label>
            <div className="relative">
              <User className="w-4 h-4 text-slate-400 absolute left-3.5 top-3" />
              <input
                type="text"
                required
                value={username}
                onChange={(e) => setUsername(e.target.value)}
                className="w-full bg-slate-800/80 text-white text-xs pl-10 pr-4 py-2.5 rounded-xl border border-slate-600 focus:outline-none focus:ring-2 focus:ring-teal-500 focus:border-teal-500 transition-all placeholder:text-slate-500"
                placeholder="Enter your username"
              />
            </div>
          </div>

          <div>
            <label className="block text-xs font-semibold text-slate-300 mb-1.5">
              Password
            </label>
            <div className="relative">
              <Lock className="w-4 h-4 text-slate-400 absolute left-3.5 top-3" />
              <input
                type="password"
                required
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                className="w-full bg-slate-800/80 text-white text-xs pl-10 pr-4 py-2.5 rounded-xl border border-slate-600 focus:outline-none focus:ring-2 focus:ring-teal-500 focus:border-teal-500 transition-all placeholder:text-slate-500"
                placeholder="••••••••"
              />
            </div>
          </div>

          {/* Quick Demo Credentials Preset Pill */}
          <div className="flex items-center justify-between text-[11px] pt-1 text-slate-400">
            <span>Demo: alex / password123</span>
            <button
              type="button"
              onClick={() => {
                setUsername('alex');
                setPassword('password123');
              }}
              className="text-teal-400 hover:text-teal-300 underline font-semibold"
            >
              Fill Demo User
            </button>
          </div>

          <button
            type="submit"
            disabled={isLoading}
            className="w-full py-3 px-4 bg-gradient-to-r from-teal-500 to-indigo-600 hover:from-teal-600 hover:to-indigo-700 text-white rounded-xl text-xs font-bold shadow-lg shadow-teal-500/25 transition-all flex items-center justify-center space-x-2 mt-2 disabled:opacity-50"
          >
            <span>{isLoading ? 'Signing In...' : 'Sign In to Hub'}</span>
            <ArrowRight className="w-4 h-4" />
          </button>
        </form>

        {/* Footer Link to Register */}
        <div className="text-center mt-6 pt-6 border-t border-slate-700/60 text-xs text-slate-400">
          Don't have an account?{' '}
          <Link to="/register" className="text-teal-400 hover:text-teal-300 font-bold underline">
            Sign up here
          </Link>
        </div>
      </div>
    </div>
  );
}
