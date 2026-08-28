import React, { useState, useEffect, useRef } from 'react';
import { chatApi } from '../api/chatApi';
import { useAuth } from '../context/AuthContext';
import {
  Send,
  Sparkles,
  Bot,
  User,
  Plus,
  Flame,
  Wind,
  ShieldAlert,
  Activity,
  Heart,
  ChevronRight,
  RefreshCw,
  Clock,
  Eye
} from 'lucide-react';
import BreathingExercise from '../components/BreathingExercise';
import GroundingExercise from '../components/GroundingExercise';
import SoundPlayer from '../components/SoundPlayer';

export default function ChatCompanion() {
  const { user } = useAuth();
  const [sessions, setSessions] = useState([]);
  const [currentSessionId, setCurrentSessionId] = useState(null);
  const [messages, setMessages] = useState([]);
  const [inputText, setInputText] = useState('');
  const [isSending, setIsSending] = useState(false);
  const [suggestedReplies, setSuggestedReplies] = useState([
    "I'm feeling a bit overwhelmed with work",
    "Had a really peaceful morning today",
    "I haven't been sleeping well lately",
    "Can you guide me through a calming exercise?"
  ]);
  const [latestAnalysis, setLatestAnalysis] = useState(null);
  const [activeModalTool, setActiveModalTool] = useState(null); // 'BREATHING', 'GROUNDING', 'SOUNDSCAPE'

  const messagesEndRef = useRef(null);

  useEffect(() => {
    loadSessions();
  }, []);

  useEffect(() => {
    scrollToBottom();
  }, [messages, isSending]);

  const scrollToBottom = () => {
    messagesEndRef.current?.scrollIntoView({ behavior: 'smooth' });
  };

  const loadSessions = async () => {
    try {
      const data = await chatApi.getSessions();
      setSessions(data);
      if (data.length > 0) {
        selectSession(data[0].id);
      } else {
        startNewChat();
      }
    } catch (err) {
      console.error('Failed to load chat sessions:', err);
    }
  };

  const selectSession = async (sessionId) => {
    setCurrentSessionId(sessionId);
    try {
      const data = await chatApi.getSession(sessionId);
      setMessages(data.messages || []);
      // Extract latest user message analysis
      const userMsgs = (data.messages || []).filter((m) => m.sender === 'USER');
      if (userMsgs.length > 0) {
        const lastUser = userMsgs[userMsgs.length - 1];
        setLatestAnalysis({
          stressScore: lastUser.stressScore,
          stressCategory: lastUser.stressCategory,
          sentiment: lastUser.sentiment,
          detectedTriggers: lastUser.detectedTriggers ? lastUser.detectedTriggers.split(', ') : ['General'],
          cognitiveDistortion: lastUser.cognitiveDistortion,
        });
      }
    } catch (err) {
      console.error('Failed to load session:', err);
    }
  };

  const startNewChat = async () => {
    try {
      const newSession = await chatApi.startNewSession();
      setSessions((prev) => [newSession, ...prev]);
      setCurrentSessionId(newSession.id);
      setMessages(newSession.messages || []);
      setLatestAnalysis(null);
      setSuggestedReplies([
        "I'm feeling a bit stressed with deadlines",
        "Today was quite relaxed and productive",
        "I need a moment to ground my mind"
      ]);
    } catch (err) {
      console.error('Failed to create session:', err);
    }
  };

  const handleSend = async (textToSend) => {
    const text = textToSend || inputText;
    if (!text || !text.trim() || isSending) return;

    setInputText('');
    setIsSending(true);

    // Optimistically append user message
    const tempUserMsg = {
      id: Date.now(),
      sender: 'USER',
      messageText: text,
      stressScore: null,
      stressCategory: null,
      createdAt: new Date().toISOString(),
    };
    setMessages((prev) => [...prev, tempUserMsg]);

    try {
      const response = await chatApi.sendMessage({
        sessionId: currentSessionId,
        message: text,
      });

      // Update active session ID if newly created
      if (!currentSessionId) {
        setCurrentSessionId(response.sessionId);
      }

      // Replace optimistic message and append AI message
      setMessages((prev) => [
        ...prev.filter((m) => m.id !== tempUserMsg.id),
        response.userMessage,
        response.aiMessage,
      ]);

      if (response.suggestedReplies && response.suggestedReplies.length > 0) {
        setSuggestedReplies(response.suggestedReplies);
      }

      if (response.analysis) {
        setLatestAnalysis(response.analysis);
      }
    } catch (err) {
      console.error('Error sending message:', err);
    } finally {
      setIsSending(false);
    }
  };

  const getScoreBadge = (score, category) => {
    if (score === null || score === undefined) return null;
    let colorClass = 'bg-emerald-100 text-emerald-800 border-emerald-200';
    if (score > 85) colorClass = 'bg-rose-100 text-rose-800 border-rose-200';
    else if (score > 65) colorClass = 'bg-amber-100 text-amber-800 border-amber-200';
    else if (score > 30) colorClass = 'bg-cyan-100 text-cyan-800 border-cyan-200';

    return (
      <span className={`inline-flex items-center px-2 py-0.5 rounded-md text-[10px] font-bold border ${colorClass}`}>
        Stress: {score}% ({category})
      </span>
    );
  };

  return (
    <div className="h-[calc(100vh-120px)] flex flex-col md:flex-row gap-4 animate-in fade-in duration-200">
      {/* 1. Left Sessions History Panel */}
      <div className="w-full md:w-64 bg-white rounded-3xl p-4 border border-slate-200/80 shadow-xs flex flex-col justify-between hidden lg:flex">
        <div>
          <div className="flex items-center justify-between mb-3">
            <span className="text-xs font-bold text-slate-700">Check-in Sessions</span>
            <button
              onClick={startNewChat}
              className="p-1.5 rounded-xl bg-teal-50 text-teal-700 hover:bg-teal-100 transition-colors flex items-center space-x-1 text-[11px] font-bold"
              title="Start New Companion Check-in"
            >
              <Plus className="w-3.5 h-3.5" />
              <span>New</span>
            </button>
          </div>

          <div className="space-y-1.5 max-h-[calc(100vh-260px)] overflow-y-auto">
            {sessions.map((s) => (
              <button
                key={s.id}
                onClick={() => selectSession(s.id)}
                className={`w-full text-left p-2.5 rounded-2xl text-xs transition-all flex items-center justify-between ${
                  currentSessionId === s.id
                    ? 'bg-teal-50 border border-teal-200/80 text-teal-900 font-bold'
                    : 'text-slate-600 hover:bg-slate-50 border border-transparent'
                }`}
              >
                <div className="truncate pr-2">
                  <span className="block truncate">{s.sessionTitle}</span>
                  <span className="text-[10px] text-slate-400 font-normal">
                    {new Date(s.startedAt).toLocaleDateString()}
                  </span>
                </div>
                {s.averageStressScore > 0 && (
                  <span className="text-[10px] px-1.5 py-0.5 rounded bg-white text-slate-700 border border-slate-200">
                    {s.averageStressScore}%
                  </span>
                )}
              </button>
            ))}
          </div>
        </div>

        {/* Companion Persona Status */}
        <div className="p-3 bg-gradient-to-tr from-teal-50 to-indigo-50 border border-teal-100 rounded-2xl text-xs">
          <div className="flex items-center space-x-2 text-teal-900 font-bold mb-1">
            <Bot className="w-4 h-4 text-teal-600" />
            <span>Companion: Serene</span>
          </div>
          <p className="text-[10px] text-slate-500 leading-tight">
            Trained with empathetic active listening & stress classification.
          </p>
        </div>
      </div>

      {/* 2. Center Chat Flow */}
      <div className="flex-1 bg-white rounded-3xl border border-slate-200/80 shadow-sm flex flex-col overflow-hidden">
        {/* Chat Header */}
        <div className="px-6 py-4 bg-slate-50/70 border-b border-slate-100 flex items-center justify-between">
          <div className="flex items-center space-x-3">
            <div className="relative">
              <div className="w-10 h-10 rounded-2xl bg-gradient-to-tr from-teal-500 to-indigo-600 flex items-center justify-center text-white shadow-md shadow-teal-500/20">
                <Bot className="w-5 h-5" />
              </div>
              <span className="absolute -bottom-0.5 -right-0.5 w-3 h-3 bg-emerald-500 border-2 border-white rounded-full"></span>
            </div>
            <div>
              <h3 className="text-sm font-bold text-slate-800">Serene • Daily Companion</h3>
              <p className="text-[11px] text-slate-500">Mode 1: Adaptive question flow & stress detection</p>
            </div>
          </div>

          <button
            onClick={startNewChat}
            className="md:hidden p-2 rounded-xl bg-teal-50 text-teal-700 text-xs font-bold flex items-center space-x-1"
          >
            <Plus className="w-3.5 h-3.5" />
            <span>New Check-in</span>
          </button>
        </div>

        {/* Message Thread */}
        <div className="flex-1 p-4 md:p-6 overflow-y-auto space-y-4">
          {messages.map((m) => (
            <div
              key={m.id}
              className={`flex items-start space-x-3 ${m.sender === 'USER' ? 'flex-row-reverse space-x-reverse' : ''}`}
            >
              {/* Avatar */}
              <div
                className={`w-8 h-8 rounded-xl flex items-center justify-center flex-shrink-0 text-xs font-bold ${
                  m.sender === 'USER'
                    ? 'bg-indigo-600 text-white shadow-sm'
                    : 'bg-teal-100 text-teal-800 border border-teal-200'
                }`}
              >
                {m.sender === 'USER' ? <User className="w-4 h-4" /> : <Bot className="w-4 h-4" />}
              </div>

              {/* Message Bubble & Metadata */}
              <div className={`max-w-lg ${m.sender === 'USER' ? 'items-end' : 'items-start'}`}>
                <div
                  className={`p-4 rounded-3xl text-xs md:text-sm leading-relaxed shadow-xs ${
                    m.sender === 'USER'
                      ? 'bg-gradient-to-r from-teal-600 to-indigo-600 text-white rounded-tr-none'
                      : 'bg-slate-100/90 text-slate-800 border border-slate-200/70 rounded-tl-none'
                  }`}
                >
                  {m.messageText}
                </div>

                {/* Real-Time ML Analysis Chips on User Messages */}
                {m.sender === 'USER' && m.stressScore !== null && (
                  <div className="flex flex-wrap items-center gap-1.5 mt-1.5 justify-end">
                    {getScoreBadge(m.stressScore, m.stressCategory)}
                    {m.sentiment && (
                      <span className="text-[9px] px-1.5 py-0.5 rounded bg-slate-100 text-slate-600 font-semibold border border-slate-200">
                        {m.sentiment}
                      </span>
                    )}
                    {m.cognitiveDistortion && (
                      <span className="text-[9px] px-1.5 py-0.5 rounded bg-rose-50 text-rose-700 font-bold border border-rose-200">
                        ⚠️ {m.cognitiveDistortion}
                      </span>
                    )}
                  </div>
                )}
              </div>
            </div>
          ))}

          {isSending && (
            <div className="flex items-center space-x-3">
              <div className="w-8 h-8 rounded-xl bg-teal-100 text-teal-800 flex items-center justify-center">
                <Bot className="w-4 h-4" />
              </div>
              <div className="p-3.5 bg-slate-100 rounded-2xl rounded-tl-none text-xs text-slate-500 flex items-center space-x-2">
                <div className="w-1.5 h-1.5 bg-teal-500 rounded-full animate-bounce"></div>
                <div className="w-1.5 h-1.5 bg-teal-500 rounded-full animate-bounce [animation-delay:0.2s]"></div>
                <div className="w-1.5 h-1.5 bg-teal-500 rounded-full animate-bounce [animation-delay:0.4s]"></div>
                <span className="ml-1 text-[11px]">Serene is reflecting...</span>
              </div>
            </div>
          )}

          <div ref={messagesEndRef} />
        </div>

        {/* Suggested Quick Reply Chips */}
        {suggestedReplies.length > 0 && !isSending && (
          <div className="px-4 py-2 bg-slate-50/70 border-t border-slate-100 flex items-center space-x-2 overflow-x-auto">
            <span className="text-[10px] font-bold text-slate-400 uppercase tracking-tight flex-shrink-0">
              Suggestions:
            </span>
            {suggestedReplies.map((chip, idx) => (
              <button
                key={idx}
                onClick={() => handleSend(chip)}
                className="px-3 py-1.5 rounded-xl bg-white border border-slate-200 text-slate-700 hover:border-teal-400 hover:bg-teal-50 hover:text-teal-900 text-xs whitespace-nowrap transition-all shadow-2xs font-medium"
              >
                {chip}
              </button>
            ))}
          </div>
        )}

        {/* Message Input Box */}
        <form
          onSubmit={(e) => {
            e.preventDefault();
            handleSend();
          }}
          className="p-4 bg-white border-t border-slate-100 flex items-center space-x-2"
        >
          <input
            type="text"
            value={inputText}
            onChange={(e) => setInputText(e.target.value)}
            placeholder="Share what is on your mind or how your body feels..."
            className="flex-1 text-xs md:text-sm p-3 rounded-2xl bg-slate-50 border border-slate-200 focus:outline-none focus:ring-2 focus:ring-teal-500/20 focus:border-teal-500 transition-all placeholder:text-slate-400"
          />
          <button
            type="submit"
            disabled={!inputText.trim() || isSending}
            className="p-3 bg-teal-600 hover:bg-teal-700 text-white rounded-2xl shadow-md shadow-teal-600/20 transition-all disabled:opacity-40"
          >
            <Send className="w-4 h-4" />
          </button>
        </form>
      </div>

      {/* 3. Right Real-Time Stress Signals & Quick Interventions Panel */}
      <div className="w-full lg:w-72 bg-white rounded-3xl p-5 border border-slate-200/80 shadow-xs flex flex-col justify-between hidden xl:flex">
        <div>
          <div className="flex items-center space-x-2 text-xs font-bold text-slate-700 mb-4 pb-2 border-b border-slate-100">
            <Activity className="w-4 h-4 text-teal-600" />
            <span>Live Emotional Signals</span>
          </div>

          {latestAnalysis ? (
            <div className="space-y-4">
              {/* Stress Gauge Card */}
              <div className="p-4 rounded-2xl bg-slate-50 border border-slate-200 text-center">
                <span className="text-[10px] font-bold uppercase text-slate-500">Detected Stress</span>
                <div className="text-3xl font-black text-slate-800 my-1">
                  {latestAnalysis.stressScore}%
                </div>
                <span
                  className={`text-[10px] font-extrabold px-2.5 py-0.5 rounded-full uppercase ${
                    latestAnalysis.stressScore > 65
                      ? 'bg-rose-100 text-rose-700'
                      : latestAnalysis.stressScore > 30
                      ? 'bg-cyan-100 text-cyan-700'
                      : 'bg-emerald-100 text-emerald-700'
                  }`}
                >
                  {latestAnalysis.stressCategory}
                </span>
              </div>

              {/* Detected Triggers */}
              <div>
                <span className="text-[11px] font-bold text-slate-500 block mb-1.5">Detected Factors:</span>
                <div className="flex flex-wrap gap-1.5">
                  {latestAnalysis.detectedTriggers.map((t, idx) => (
                    <span
                      key={idx}
                      className="text-[10px] font-semibold px-2.5 py-1 rounded-lg bg-indigo-50 text-indigo-700 border border-indigo-100"
                    >
                      {t}
                    </span>
                  ))}
                </div>
              </div>

              {/* Cognitive Distortions alert */}
              {latestAnalysis.cognitiveDistortion && (
                <div className="p-3 rounded-2xl bg-amber-50 border border-amber-200 text-[11px] text-amber-900 leading-snug">
                  <strong className="block font-bold">Cognitive Cue:</strong>
                  {latestAnalysis.cognitiveDistortion} detected. Practice cognitive reframing.
                </div>
              )}
            </div>
          ) : (
            <div className="text-center py-6 text-slate-400 text-xs">
              <Sparkles className="w-6 h-6 mx-auto mb-2 opacity-40 text-teal-600" />
              <p>Type a message to see real-time NLP stress analysis.</p>
            </div>
          )}
        </div>

        {/* Quick Launch Coping Modal Buttons */}
        <div className="space-y-2 pt-4 border-t border-slate-100">
          <span className="text-[11px] font-bold text-slate-600 block">Immediate Interventions:</span>
          <button
            onClick={() => setActiveModalTool('BREATHING')}
            className="w-full p-2.5 rounded-xl bg-teal-50 hover:bg-teal-100 text-teal-800 text-xs font-bold flex items-center justify-between transition-colors"
          >
            <span className="flex items-center space-x-2">
              <Wind className="w-4 h-4 text-teal-600" />
              <span>4-7-8 Breathing</span>
            </span>
            <ChevronRight className="w-3.5 h-3.5 text-teal-500" />
          </button>

          <button
            onClick={() => setActiveModalTool('GROUNDING')}
            className="w-full p-2.5 rounded-xl bg-indigo-50 hover:bg-indigo-100 text-indigo-800 text-xs font-bold flex items-center justify-between transition-colors"
          >
            <span className="flex items-center space-x-2">
              <Eye className="w-4 h-4 text-indigo-600" />
              <span>5-4-3-2-1 Grounding</span>
            </span>
            <ChevronRight className="w-3.5 h-3.5 text-indigo-500" />
          </button>
        </div>
      </div>

      {/* Tool Modal Popup */}
      {activeModalTool && (
        <div className="fixed inset-0 z-50 bg-slate-900/60 backdrop-blur-sm flex items-center justify-center p-4">
          <div className="bg-white rounded-3xl max-w-xl w-full p-4 relative">
            <button
              onClick={() => setActiveModalTool(null)}
              className="absolute top-4 right-4 text-slate-400 hover:text-slate-700 text-xs font-bold bg-slate-100 p-2 rounded-xl"
            >
              ✕ Close
            </button>
            <div className="pt-4">
              {activeModalTool === 'BREATHING' && (
                <BreathingExercise onComplete={() => setActiveModalTool(null)} />
              )}
              {activeModalTool === 'GROUNDING' && (
                <GroundingExercise onComplete={() => setActiveModalTool(null)} />
              )}
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
