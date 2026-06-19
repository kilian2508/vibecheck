import { Card, CardMedia, CardContent, CardActionArea, Typography, Box, Rating } from '@mui/material';
import CalendarMonth from '@mui/icons-material/CalendarMonth';
import LocationOn from '@mui/icons-material/LocationOn';
import { useNavigate } from 'react-router-dom';
import type { Event } from '../types';

const PLACEHOLDER_IMG = 'https://via.placeholder.com/400x300?text=No+Image';

interface EventCardProps {
  event: Event;
}

export default function EventCard({ event }: EventCardProps) {
  const navigate = useNavigate();

  return (
    <Card>
      <CardActionArea onClick={() => navigate(`/events/${event.id}`)}>
        <CardMedia
          component="img"
          height="200"
          image={event.imageUrl || PLACEHOLDER_IMG}
          alt={event.title}
          onError={(e) => {
            (e.target as HTMLImageElement).src = PLACEHOLDER_IMG;
          }}
          sx={{ objectFit: 'cover' }}
        />
        <CardContent>
          <Typography variant="h6" noWrap>
            {event.title}
          </Typography>
          <Box sx={{ display: 'flex', alignItems: 'center', gap: 0.5, mt: 0.5, color: 'text.secondary' }}>
            <CalendarMonth fontSize="small" />
            <Typography variant="body2">
              {new Date(event.eventDate).toLocaleDateString('en-US', {
                year: 'numeric',
                month: 'long',
                day: 'numeric',
              })}
            </Typography>
          </Box>
          <Box sx={{ display: 'flex', alignItems: 'center', gap: 0.5, mt: 0.5, color: 'text.secondary' }}>
            <LocationOn fontSize="small" />
            <Typography variant="body2">{event.location}</Typography>
          </Box>
          <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, mt: 1 }}>
            <Rating value={event.averageRating ?? 0} precision={0.1} readOnly size="small" />
            <Typography variant="body2" color="text.secondary">
              {event.averageRating != null ? event.averageRating.toFixed(1) : 'No ratings'}
            </Typography>
          </Box>
        </CardContent>
      </CardActionArea>
    </Card>
  );
}
