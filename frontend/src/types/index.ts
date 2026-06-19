export interface Artist {
  id: number;
  firstName: string;
  lastName: string;
  description: string;
  imageUrl: string;
}

export interface Event {
  id: number;
  title: string;
  location: string;
  eventDate: string;
  imageUrl: string;
  averageRating: number | null;
}

export interface EventDetail extends Event {
  artists: Artist[];
  ratings: Rating[];
}

export interface Rating {
  id: number;
  stars: number;
  comment: string;
  createdAt: string;
}

export interface RatingRequest {
  stars: number;
  comment: string;
}

export interface Page<T> {
  content: T[];
  totalPages: number;
  totalElements: number;
  number: number;
  size: number;
  first: boolean;
  last: boolean;
}
