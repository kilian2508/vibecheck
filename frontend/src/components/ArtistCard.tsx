import { Card, CardMedia, CardContent, CardActionArea, Typography } from '@mui/material';
import { useNavigate } from 'react-router-dom';
import type { Artist } from '../types';

const PLACEHOLDER_IMG = 'https://via.placeholder.com/400x300?text=No+Image';

interface ArtistCardProps {
  artist: Artist;
}

export default function ArtistCard({ artist }: ArtistCardProps) {
  const navigate = useNavigate();

  return (
    <Card>
      <CardActionArea onClick={() => navigate(`/events/artist/${artist.id}`)}>
        <CardMedia
          component="img"
          height="220"
          image={artist.imageUrl || PLACEHOLDER_IMG}
          alt={`${artist.firstName} ${artist.lastName}`}
          onError={(e) => {
            (e.target as HTMLImageElement).src = PLACEHOLDER_IMG;
          }}
          sx={{ objectFit: 'cover' }}
        />
        <CardContent>
          <Typography variant="h6" noWrap>
            {artist.firstName} {artist.lastName}
          </Typography>
          <Typography
            variant="body2"
            color="text.secondary"
            sx={{
              display: '-webkit-box',
              WebkitLineClamp: 3,
              WebkitBoxOrient: 'vertical',
              overflow: 'hidden',
            }}
          >
            {artist.description}
          </Typography>
        </CardContent>
      </CardActionArea>
    </Card>
  );
}
