import axios from 'axios';

import { userStore } from '@/store/userStore';

const apiClient = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:18080',
  timeout: 10000
});

apiClient.interceptors.request.use((config) => {
  const token = userStore.getState().token;
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

export { apiClient };

