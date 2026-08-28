import React from 'react';
import { LifeBuoy, Phone, MessageSquare, X, ExternalLink, HeartHandshake } from 'lucide-react';

export default function SOSModal({ onClose }) {
  const hotlines = [
    {
      country: 'United States & Canada',
      name: '988 Suicide & Crisis Lifeline',
      number: '988',
      tel: 'tel:988',
      desc: 'Free, confidential support 24/7. Call or Text 988.',
    },
    {
      country: 'United States',
      name: 'Crisis Text Line',
      number: 'Text HOME to 741741',
      tel: 'sms:741741?body=HOME',
      desc: 'Connect with a volunteer Crisis Counselor 24/7.',
    },
    {
      country: 'India',
      name: 'Tele-MANAS & Vandrevala Foundation',
      number: '14416 / +91 9999 666 555',
      tel: 'tel:14416',
      desc: 'Govt. 24/7 Mental Health Helpline & free psychological counseling.',
    },
    {
      country: 'United Kingdom',
      name: 'Samaritans Helpline',
      number: '116 123',
      tel: 'tel:116123',
      desc: 'Whatever you are going through, a Samaritan will face it with you 24/7.',
    },
    {
      country: 'International / Global',
      name: 'Befrienders Worldwide Directory',
      number: 'befrienders.org',
      link: 'https://www.befrienders.org/',
      desc: 'Find emergency emotional support hotlines in over 32 countries.',
    },
  ];

  return (
    <div className="fixed inset-0 z-50 bg-slate-900/60 backdrop-blur-sm flex items-center justify-center p-4">
      <div className="bg-white rounded-3xl max-w-lg w-full border border-rose-100 shadow-2xl overflow-hidden animate-in zoom-in-95 duration-200">
        {/* Header */}
        <div className="p-6 bg-gradient-to-r from-rose-500 to-rose-600 text-white flex items-start justify-between">
          <div className="flex items-center space-x-3">
            <div className="p-2.5 rounded-2xl bg-white/15">
              <LifeBuoy className="w-6 h-6 text-white" />
            </div>
            <div>
              <h3 className="text-lg font-bold">Immediate Crisis Support</h3>
              <p className="text-xs text-rose-100">You are never alone. Confidential help is available 24/7.</p>
            </div>
          </div>
          <button
            onClick={onClose}
            className="p-1.5 rounded-xl hover:bg-white/20 transition-colors text-white/80 hover:text-white"
          >
            <X className="w-5 h-5" />
          </button>
        </div>

        {/* Content */}
        <div className="p-6 space-y-3 max-h-[65vh] overflow-y-auto">
          <div className="p-3 bg-amber-50 border border-amber-200 rounded-2xl text-xs text-amber-900 flex items-start space-x-2">
            <HeartHandshake className="w-4 h-4 text-amber-600 mt-0.5 flex-shrink-0" />
            <span>
              If you or someone you know is in immediate danger, please call your local emergency services (e.g. 911, 112, 999) right away.
            </span>
          </div>

          <div className="space-y-2.5 pt-2">
            {hotlines.map((h, idx) => (
              <div
                key={idx}
                className="p-3.5 rounded-2xl border border-slate-200/80 hover:border-rose-300 hover:bg-rose-50/30 transition-all flex items-center justify-between"
              >
                <div>
                  <span className="text-[10px] font-bold uppercase tracking-wider text-rose-600 block">
                    {h.country}
                  </span>
                  <span className="text-xs font-bold text-slate-800 block">{h.name}</span>
                  <span className="text-[11px] text-slate-500">{h.desc}</span>
                </div>

                {h.tel ? (
                  <a
                    href={h.tel}
                    className="flex items-center space-x-1.5 px-3 py-2 bg-rose-600 hover:bg-rose-700 text-white rounded-xl text-xs font-bold shadow-sm flex-shrink-0 ml-3"
                  >
                    <Phone className="w-3.5 h-3.5" />
                    <span>{h.number}</span>
                  </a>
                ) : (
                  <a
                    href={h.link}
                    target="_blank"
                    rel="noreferrer"
                    className="flex items-center space-x-1 px-3 py-2 bg-slate-100 hover:bg-slate-200 text-slate-700 rounded-xl text-xs font-bold flex-shrink-0 ml-3"
                  >
                    <span>Visit</span>
                    <ExternalLink className="w-3.5 h-3.5" />
                  </a>
                )}
              </div>
            ))}
          </div>
        </div>

        {/* Footer */}
        <div className="p-4 bg-slate-50 border-t border-slate-100 text-center">
          <button
            onClick={onClose}
            className="w-full py-2.5 bg-slate-200 hover:bg-slate-300 text-slate-700 rounded-xl text-xs font-bold transition-colors"
          >
            Close Window
          </button>
        </div>
      </div>
    </div>
  );
}
