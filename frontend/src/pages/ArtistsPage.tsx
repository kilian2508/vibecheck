import { useEffect } from 'react';
import { Grid, Typography } from '@mui/material';
import { useArtistStore } from '../store/artistStore';
import ArtistCard from '../components/ArtistCard';
import LoadingSpinner from '../components/LoadingSpinner';
import ErrorAlert from '../components/ErrorAlert';

export default function ArtistsPage() {
  const { artists, loading, error, fetchArtists } = useArtistStore();

  useEffect(() => {
    fetchArtists();
  }, [fetchArtists]);

  if (loading) return <LoadingSpinner />;
  if (error) return <ErrorAlert message={error} />;

  return (
    <>
      <Typography variant="h4" gutterBottom>
        Artists
      </Typography>
      <Grid container spacing={3}>
        {artists.map((artist) => (
          <Grid key={artist.id} size={{ xs: 12, sm: 6, md: 4 }}>
            <ArtistCard artist={artist} />
          </Grid>
        ))}
      </Grid>
    </>
  );
}
