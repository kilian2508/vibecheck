import api from './axios';
import type { Rating, RatingRequest } from '../types';

export const getRatingsByEvent = (eventId: number) =>
  api.get<Rating[]>(`/ratings/event/${eventId}`).then((res) => res.data);

export const addRating = (eventId: number, data: RatingRequest) =>
  api.post<Rating>(`/ratings/event/${eventId}`, data).then((res) => res.data);
