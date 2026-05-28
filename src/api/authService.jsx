import api from "./axiosconfig";

export const login = async (username, password) => {
  const res = await api.post("/auth/login", { username, password });
  localStorage.setItem("token", res.data.token);
  localStorage.setItem("role", res.data.role);
  return res.data;
};

export const registerUser = async (user) => {
  return api.post("/auth/register", user);
};

export const logout = () => {
  localStorage.removeItem("token");
};

