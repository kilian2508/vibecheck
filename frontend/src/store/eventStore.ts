import { create } from 'zustand';
import type { Event, Page } from '../types';
import { getEvents } from '../api/eventApi';

interface EventState {
  page: Page<Event> | null;
  currentPage: number;
  pageSize: number;
  sort: string;
  loading: boolean;
  error: string | null;
  fetchEvents: (page?: number, size?: number, sort?: string) => Promise<void>;
  setSort: (sort: string) => void;
}

export const useEventStore = create<EventState>((set, get) => ({
  page: null,
  currentPage: 0,
  pageSize: 12,
  sort: 'eventDate,asc',
  loading: false,
  error: null,
  fetchEvents: async (page?: number, size?: number, sort?: string) => {
    const state = get();
    const p = page ?? state.currentPage;
    const s = size ?? state.pageSize;
    const so = sort ?? state.sort;
    set({ loading: true, error: null, currentPage: p, pageSize: s, sort: so });
    try {
      const data = await getEvents(p, s, so);
      set({ page: data, loading: false });
    } catch {
      set({ error: 'Failed to load events.', loading: false });
    }
  },
  setSort: (sort: string) => {
    set({ sort });
  },
}));
