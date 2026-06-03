import axios from 'axios';

const api = axios.create({
  baseURL: process.env.NEXT_PUBLIC_API_BASE_URL || 'http://localhost:4040/api',
  headers: {
    'Content-Type': 'application/json',
  },
});

export const fetcher = (url: string) => api.get(url).then((res) => res.data);

export const authApi = {
  login: (payload: { email: string; password: string }) => api.post('/auth/login', payload),
  register: (payload: { name: string; email: string; password: string }) => api.post('/auth/register', payload),
};

export default api;
