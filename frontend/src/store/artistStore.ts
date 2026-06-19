import { create } from 'zustand';
import type { Artist } from '../types';
import { getAllArtists } from '../api/artistApi';

interface ArtistState {
  artists: Artist[];
  loading: boolean;
  error: string | null;
  fetchArtists: () => Promise<void>;
}

export const useArtistStore = create<ArtistState>((set) => ({
  artists: [],
  loading: false,
  error: null,
  fetchArtists: async () => {
    set({ loading: true, error: null });
    try {
      const artists = await getAllArtists();
      set({ artists, loading: false });
    } catch {
      set({ error: 'Failed to load artists.', loading: false });
    }
  },
}));
