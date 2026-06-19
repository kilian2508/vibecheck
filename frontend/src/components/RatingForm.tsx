import { useState } from 'react';
import {
  Box,
  TextField,
  Button,
  Rating as MuiRating,
  Typography,
  Alert,
  Paper,
} from '@mui/material';
import Send from '@mui/icons-material/Send';
import { useRatingStore } from '../store/ratingStore';

interface RatingFormProps {
  eventId: number;
  onSuccess: () => void;
}

export default function RatingForm({ eventId, onSuccess }: RatingFormProps) {
  const [stars, setStars] = useState<number | null>(null);
  const [comment, setComment] = useState('');
  const { submitting, error, success, submitRating, resetStatus } = useRatingStore();

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!stars || !comment.trim()) return;
    const ok = await submitRating(eventId, { stars, comment: comment.trim() });
    if (ok) {
      setStars(null);
      setComment('');
      onSuccess();
    }
  };

  return (
    <Paper variant="outlined" sx={{ p: 3 }}>
      <Typography variant="h6" gutterBottom>
        Leave a Rating
      </Typography>
      <Box component="form" onSubmit={handleSubmit} sx={{ display: 'flex', flexDirection: 'column', gap: 2 }}>
        <Box>
          <Typography variant="body2" color="text.secondary" gutterBottom>
            Your rating
          </Typography>
          <MuiRating
            value={stars}
            onChange={(_, v) => {
              setStars(v);
              resetStatus();
            }}
            size="large"
          />
        </Box>
        <TextField
          label="Comment"
          multiline
          rows={3}
          value={comment}
          onChange={(e) => {
            setComment(e.target.value);
            resetStatus();
          }}
          required
          inputProps={{ maxLength: 1000 }}
        />
        <Button
          type="submit"
          variant="contained"
          endIcon={<Send />}
          disabled={!stars || !comment.trim() || submitting}
          sx={{ alignSelf: 'flex-start' }}
        >
          {submitting ? 'Submitting…' : 'Submit Rating'}
        </Button>
        {success && (
          <Alert severity="success" onClose={resetStatus}>
            Rating submitted successfully!
          </Alert>
        )}
        {error && (
          <Alert severity="error" onClose={resetStatus}>
            {error}
          </Alert>
        )}
      </Box>
    </Paper>
  );
}
