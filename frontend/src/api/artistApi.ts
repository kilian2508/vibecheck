import api from './axios';
import type { Artist } from '../types';

export const getAllArtists = () =>
  api.get<Artist[]>('/artists').then((res) => res.data);

export const getArtistById = (id: number) =>
  api.get<Artist>(`/artists/${id}`).then((res) => res.data);
