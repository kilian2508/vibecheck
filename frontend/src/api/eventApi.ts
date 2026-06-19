import api from './axios';
import type { Event, EventDetail, Page } from '../types';

export const getEvents = (page = 0, size = 12, sort?: string) => {
  const params: Record<string, string | number> = { page, size };
  if (sort) params.sort = sort;
  return api.get<Page<Event>>('/events', { params }).then((res) => res.data);
};

export const getEventById = (id: number) =>
  api.get<EventDetail>(`/events/${id}`).then((res) => res.data);

export const getEventsByArtist = (artistId: number) =>
  api.get<Event[]>(`/events/artist/${artistId}`).then((res) => res.data);
