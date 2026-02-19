import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
    baseURL: API_BASE_URL,
    headers: {
        'Content-Type': 'application/json',
    },
});

export const menuAPI = {
    getAll: () => api.get('/menu'),
    getAvailable: () => api.get('/menu/available'),
    getByCategory: (category) => api.get(`/menu/category/${category}`),
};

export const aiAPI = {
    getRecommendation: (mood, time) =>
        api.get(`/ai/recommend?mood=${mood}&time=${time}`),
    getWaitTime: (queueLength) =>
        api.get(`/ai/wait-time?queueLength=${queueLength}`),
};

export const orderAPI = {
    placeOrder: (orderData) => api.post('/orders', orderData),
    trackOrder: (orderNumber) => api.get(`/orders/track/${orderNumber}`),
};

export default api;