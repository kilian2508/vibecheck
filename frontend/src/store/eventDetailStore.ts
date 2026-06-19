import { create } from 'zustand';
import type { EventDetail } from '../types';
import { getEventById } from '../api/eventApi';

interface EventDetailState {
  event: EventDetail | null;
  loading: boolean;
  error: string | null;
  fetchEvent: (id: number) => Promise<void>;
  clearEvent: () => void;
}

export const useEventDetailStore = create<EventDetailState>((set) => ({
  event: null,
  loading: false,
  error: null,
  fetchEvent: async (id: number) => {
    set({ loading: true, error: null, event: null });
    try {
      const event = await getEventById(id);
      set({ event, loading: false });
    } catch {
      set({ error: 'Failed to load event details.', loading: false });
    }
  },
  clearEvent: () => set({ event: null, error: null }),
}));
