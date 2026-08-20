import { createContext, useContext, useEffect, useMemo, useState } from "react";
import { readStorage, removeStorage, writeStorage } from "../utils/storage";

const AUTH_KEY = "blushcart_auth";
const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(() => readStorage(AUTH_KEY, null));

  useEffect(() => {
    if (user) writeStorage(AUTH_KEY, user);
    else removeStorage(AUTH_KEY);
  }, [user]);

  const login = ({ email, password, name }) => {
    if (!email || !password) {
      throw new Error("Please enter email and password.");
    }
    const nextUser = {
      name: name || email.split("@")[0],
      email,
      mobile: "9876543210",
      token: `demo-${Date.now()}`,
    };
    setUser(nextUser);
    return nextUser;
  };

  const register = ({ name, email, mobile, password, confirmPassword }) => {
    if (!name || !email || !password) {
      throw new Error("Please fill in all required fields.");
    }
    if (password !== confirmPassword) {
      throw new Error("Passwords do not match.");
    }
    const nextUser = {
      name,
      email,
      mobile: mobile || "",
      token: `demo-${Date.now()}`,
    };
    setUser(nextUser);
    return nextUser;
  };

  const updateProfile = (fields) => {
    setUser((prev) => (prev ? { ...prev, ...fields } : prev));
  };

  const logout = () => setUser(null);

  const value = useMemo(
    () => ({
      user,
      isAuthenticated: Boolean(user),
      login,
      register,
      logout,
      updateProfile,
    }),
    [user]
  );

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error("useAuth must be used within AuthProvider");
  }
  return context;
}
