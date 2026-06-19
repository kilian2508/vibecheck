import { useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import {
  Typography,
  Box,
  Chip,
  Rating,
  Divider,
  CardMedia,
  Button,
} from '@mui/material';
import ArrowBack from '@mui/icons-material/ArrowBack';
import CalendarMonth from '@mui/icons-material/CalendarMonth';
import LocationOn from '@mui/icons-material/LocationOn';
import { useEventDetailStore } from '../store/eventDetailStore';
import RatingList from '../components/RatingList';
import RatingForm from '../components/RatingForm';
import LoadingSpinner from '../components/LoadingSpinner';
import ErrorAlert from '../components/ErrorAlert';

const PLACEHOLDER_IMG = 'https://via.placeholder.com/800x400?text=No+Image';

export default function EventDetailPage() {
  const { eventId } = useParams<{ eventId: string }>();
  const navigate = useNavigate();
  const { event, loading, error, fetchEvent, clearEvent } = useEventDetailStore();

  useEffect(() => {
    if (eventId) fetchEvent(Number(eventId));
    return () => clearEvent();
  }, [eventId, fetchEvent, clearEvent]);

  if (loading) return <LoadingSpinner />;
  if (error) return <ErrorAlert message={error} />;
  if (!event) return null;

  const handleRatingSuccess = () => {
    fetchEvent(event.id);
  };

  return (
    <>
      <Button startIcon={<ArrowBack />} onClick={() => navigate(-1)} sx={{ mb: 2 }}>
        Back
      </Button>

      <CardMedia
        component="img"
        height="350"
        image={event.imageUrl || PLACEHOLDER_IMG}
        alt={event.title}
        onError={(e) => {
          (e.target as HTMLImageElement).src = PLACEHOLDER_IMG;
        }}
        sx={{ borderRadius: 3, objectFit: 'cover', mb: 3 }}
      />

      <Typography variant="h4" gutterBottom>
        {event.title}
      </Typography>

      <Box sx={{ display: 'flex', flexWrap: 'wrap', gap: 3, mb: 2, alignItems: 'center' }}>
        <Box sx={{ display: 'flex', alignItems: 'center', gap: 0.5 }}>
          <CalendarMonth color="action" />
          <Typography>
            {new Date(event.eventDate).toLocaleDateString('en-US', {
              weekday: 'long',
              year: 'numeric',
              month: 'long',
              day: 'numeric',
            })}
          </Typography>
        </Box>
        <Box sx={{ display: 'flex', alignItems: 'center', gap: 0.5 }}>
          <LocationOn color="action" />
          <Typography>{event.location}</Typography>
        </Box>
        <Box sx={{ display: 'flex', alignItems: 'center', gap: 1 }}>
          <Rating value={event.averageRating ?? 0} precision={0.1} readOnly />
          <Typography variant="h6">
            {event.averageRating != null ? event.averageRating.toFixed(1) : 'N/A'}
          </Typography>
          <Typography variant="body2" color="text.secondary">
            ({event.ratings.length} {event.ratings.length === 1 ? 'rating' : 'ratings'})
          </Typography>
        </Box>
      </Box>

      <Divider sx={{ my: 3 }} />

      <Typography variant="h5" gutterBottom>
        Artists
      </Typography>
      <Box sx={{ display: 'flex', flexWrap: 'wrap', gap: 1, mb: 3 }}>
        {event.artists.map((artist) => (
          <Chip
            key={artist.id}
            label={`${artist.firstName} ${artist.lastName}`}
            onClick={() => navigate(`/events/artist/${artist.id}`)}
            color="primary"
            variant="outlined"
            clickable
          />
        ))}
      </Box>

      <Divider sx={{ my: 3 }} />

      <Typography variant="h5" gutterBottom>
        Ratings
      </Typography>
      <RatingList ratings={event.ratings} />

      <Box sx={{ mt: 4 }}>
        <RatingForm eventId={event.id} onSuccess={handleRatingSuccess} />
      </Box>
    </>
  );
}
