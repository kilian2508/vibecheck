import { create } from 'zustand';
import type { RatingRequest } from '../types';
import { addRating } from '../api/ratingApi';

interface RatingState {
  submitting: boolean;
  error: string | null;
  success: boolean;
  submitRating: (eventId: number, data: RatingRequest) => Promise<boolean>;
  resetStatus: () => void;
}

export const useRatingStore = create<RatingState>((set) => ({
  submitting: false,
  error: null,
  success: false,
  submitRating: async (eventId: number, data: RatingRequest) => {
    set({ submitting: true, error: null, success: false });
    try {
      await addRating(eventId, data);
      set({ submitting: false, success: true });
      return true;
    } catch {
      set({ error: 'Failed to submit rating.', submitting: false });
      return false;
    }
  },
  resetStatus: () => set({ error: null, success: false }),
}));
