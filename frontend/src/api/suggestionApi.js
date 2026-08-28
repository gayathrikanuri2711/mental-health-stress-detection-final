import client from './client';

export const suggestionApi = {
  getRecommended: async (stressLevel) => {
    const params = stressLevel ? { level: stressLevel } : {};
    const response = await client.get('/suggestions/recommended', { params });
    return response.data;
  },

  getAll: async () => {
    const response = await client.get('/suggestions/all');
    return response.data;
  },

  getByCategory: async (category) => {
    const response = await client.get(`/suggestions/category/${category}`);
    return response.data;
  },

  logCompletion: async (logData) => {
    const response = await client.post('/suggestions/log', logData);
    return response.data;
  },

  getHistory: async () => {
    const response = await client.get('/suggestions/history');
    return response.data;
  },
};
