import client from './client';

export const notificationApi = {
  getSettings: async () => {
    const response = await client.get('/notifications/settings');
    return response.data;
  },

  updateSettings: async (settings) => {
    const response = await client.put('/notifications/settings', settings);
    return response.data;
  },

  getNotifications: async () => {
    const response = await client.get('/notifications');
    return response.data;
  },

  getUnreadCount: async () => {
    const response = await client.get('/notifications/unread-count');
    return response.data;
  },

  markAsRead: async (id) => {
    const response = await client.put(`/notifications/${id}/read`);
    return response.data;
  },

  markAllAsRead: async () => {
    const response = await client.put('/notifications/read-all');
    return response.data;
  },
};
