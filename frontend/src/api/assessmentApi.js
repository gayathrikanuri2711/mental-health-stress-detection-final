import client from './client';

export const assessmentApi = {
  submitAssessment: async (data) => {
    const response = await client.post('/assessment/submit', data);
    return response.data;
  },

  getLatestReport: async () => {
    const response = await client.get('/assessment/latest');
    return response.data;
  },
};
