import { create } from 'zustand';
import { persist } from 'zustand/middleware';

type UserState = {
  token: string | null;
  setToken: (token: string) => void;
  clear: () => void;
};

export const userStore = create<UserState>()(
  persist(
    (set) => ({
      token: null,
      setToken: (token) => set({ token }),
      clear: () => set({ token: null })
    }),
    {
      name: 'adx-user'
    }
  )
);

