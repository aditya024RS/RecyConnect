import axios from 'axios';
import { buildAuthBaseUrl } from './endpoints';

const API_URL = `${buildAuthBaseUrl()}/`;

const signup = (name, email, password) => {
  return axios.post(API_URL + 'register', { name, email, password });
};

const login = (email, password) => {
  return axios.post(API_URL + 'login', { email, password });
};

const logout = () => {
  localStorage.removeItem('user_token');
  localStorage.removeItem('user_role');
};

const forgotPassword = (email) => {
  return axios.post(`${API_URL}forgot-password?email=${email}`);
};

const resetPassword = (token, newPassword) => {
  return axios.post(API_URL + 'reset-password', { token, newPassword });
};

const authService = {
  signup,
  login,
  logout,
  forgotPassword,
  resetPassword,
};

export default authService;