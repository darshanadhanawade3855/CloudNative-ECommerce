import axios from "axios";

const api = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || "http://localhost:8080",
  timeout: 4000,
  headers: {
    "Content-Type": "application/json",
  },
});

api.interceptors.request.use((config) => {
  try {
    const raw = localStorage.getItem("blushcart_auth");
    if (raw) {
      const auth = JSON.parse(raw);
      if (auth?.token) {
        config.headers.Authorization = `Bearer ${auth.token}`;
      }
    }
  } catch {
    /* continue without token */
  }
  return config;
});

export async function tryApi(request, fallback) {
  try {
    const response = await request();
    return { data: response.data, fromApi: true, error: null };
  } catch (error) {
    return {
      data: typeof fallback === "function" ? fallback() : fallback,
      fromApi: false,
      error:
        error?.response?.data?.message ||
        error?.message ||
        "Something went wrong. Please try again.",
    };
  }
}

export default api;
