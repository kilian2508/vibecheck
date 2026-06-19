import { Box, Typography, Rating as MuiRating, Paper, Divider } from '@mui/material';
import type { Rating } from '../types';

interface RatingListProps {
  ratings: Rating[];
}

export default function RatingList({ ratings }: RatingListProps) {
  if (ratings.length === 0) {
    return (
      <Typography color="text.secondary" sx={{ my: 2 }}>
        No ratings yet. Be the first to rate this event!
      </Typography>
    );
  }

  return (
    <Box sx={{ display: 'flex', flexDirection: 'column', gap: 2 }}>
      {ratings.map((rating) => (
        <Paper key={rating.id} variant="outlined" sx={{ p: 2 }}>
          <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, mb: 1 }}>
            <MuiRating value={rating.stars} readOnly size="small" />
            <Typography variant="caption" color="text.secondary">
              {new Date(rating.createdAt).toLocaleDateString('en-US', {
                year: 'numeric',
                month: 'short',
                day: 'numeric',
                hour: '2-digit',
                minute: '2-digit',
              })}
            </Typography>
          </Box>
          <Divider sx={{ mb: 1 }} />
          <Typography variant="body2">{rating.comment}</Typography>
        </Paper>
      ))}
    </Box>
  );
}
