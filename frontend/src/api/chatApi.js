import client from './client';

export const chatApi = {
  sendMessage: async (data) => {
    const response = await client.post('/chat/send', data);
    return response.data;
  },

  getSessions: async () => {
    const response = await client.get('/chat/sessions');
    return response.data;
  },

  getSession: async (sessionId) => {
    const response = await client.get(`/chat/sessions/${sessionId}`);
    return response.data;
  },

  startNewSession: async () => {
    const response = await client.post('/chat/sessions/new');
    return response.data;
  },
};
