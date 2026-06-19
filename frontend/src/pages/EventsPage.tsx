import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import {
  Grid,
  Typography,
  Box,
  FormControl,
  InputLabel,
  Select,
  MenuItem,
  Pagination,
} from '@mui/material';
import type { SelectChangeEvent } from '@mui/material';
import { useEventStore } from '../store/eventStore';
import { useArtistStore } from '../store/artistStore';
import { getEventsByArtist } from '../api/eventApi';
import type { Event } from '../types';
import EventCard from '../components/EventCard';
import LoadingSpinner from '../components/LoadingSpinner';
import ErrorAlert from '../components/ErrorAlert';

const SORT_OPTIONS = [
  { value: 'eventDate,asc', label: 'Date (Earliest)' },
  { value: 'eventDate,desc', label: 'Date (Latest)' },
  { value: 'title,asc', label: 'Title (A–Z)' },
  { value: 'title,desc', label: 'Title (Z–A)' },
  { value: 'location,asc', label: 'Location (A–Z)' },
  { value: 'location,desc', label: 'Location (Z–A)' },
  { value: 'averageRating,desc', label: 'Rating (Highest)' },
  { value: 'averageRating,asc', label: 'Rating (Lowest)' },
];

export default function EventsPage() {
  const { artistId } = useParams<{ artistId: string }>();
  const { page, sort, loading, error, fetchEvents, setSort } = useEventStore();
  const { artists, fetchArtists } = useArtistStore();

  const [artistEvents, setArtistEvents] = useState<Event[] | null>(null);
  const [artistLoading, setArtistLoading] = useState(false);
  const [artistError, setArtistError] = useState<string | null>(null);

  const [filterArtistId, setFilterArtistId] = useState<string>(artistId ?? '');

  // Load artists for filter dropdown
  useEffect(() => {
    if (artists.length === 0) fetchArtists();
  }, [artists.length, fetchArtists]);

  // Fetch based on whether we're filtering by artist
  useEffect(() => {
    const id = filterArtistId || artistId;
    if (id) {
      setArtistLoading(true);
      setArtistError(null);
      getEventsByArtist(Number(id))
        .then((data) => {
          setArtistEvents(data);
          setArtistLoading(false);
        })
        .catch(() => {
          setArtistError('Failed to load events for this artist.');
          setArtistLoading(false);
        });
    } else {
      setArtistEvents(null);
      fetchEvents();
    }
  }, [filterArtistId, artistId, fetchEvents]);

  // Re-fetch paginated events when sort changes (only for non-artist-filtered view)
  useEffect(() => {
    if (!filterArtistId && !artistId) {
      fetchEvents(0);
    }
  }, [sort, filterArtistId, artistId, fetchEvents]);

  const handleSortChange = (e: SelectChangeEvent) => {
    setSort(e.target.value);
  };

  const handleFilterChange = (e: SelectChangeEvent) => {
    setFilterArtistId(e.target.value);
  };

  const handlePageChange = (_: React.ChangeEvent<unknown>, value: number) => {
    fetchEvents(value - 1);
  };

  const isFiltered = !!(filterArtistId || artistId);
  const isLoading = isFiltered ? artistLoading : loading;
  const errorMsg = isFiltered ? artistError : error;
  const events = isFiltered ? artistEvents ?? [] : page?.content ?? [];

  const filteredArtist = artists.find((a) => String(a.id) === (filterArtistId || artistId));

  return (
    <>
      <Typography variant="h4" gutterBottom>
        {filteredArtist
          ? `Events featuring ${filteredArtist.firstName} ${filteredArtist.lastName}`
          : 'Events'}
      </Typography>

      <Box sx={{ display: 'flex', gap: 2, mb: 3, flexWrap: 'wrap' }}>
        <FormControl size="small" sx={{ minWidth: 200 }}>
          <InputLabel>Filter by Artist</InputLabel>
          <Select value={filterArtistId} label="Filter by Artist" onChange={handleFilterChange}>
            <MenuItem value="">All Artists</MenuItem>
            {artists.map((a) => (
              <MenuItem key={a.id} value={String(a.id)}>
                {a.firstName} {a.lastName}
              </MenuItem>
            ))}
          </Select>
        </FormControl>

        {!isFiltered && (
          <FormControl size="small" sx={{ minWidth: 200 }}>
            <InputLabel>Sort by</InputLabel>
            <Select value={sort} label="Sort by" onChange={handleSortChange}>
              {SORT_OPTIONS.map((opt) => (
                <MenuItem key={opt.value} value={opt.value}>
                  {opt.label}
                </MenuItem>
              ))}
            </Select>
          </FormControl>
        )}
      </Box>

      {isLoading && <LoadingSpinner />}
      {errorMsg && <ErrorAlert message={errorMsg} />}

      {!isLoading && !errorMsg && (
        <>
          {events.length === 0 ? (
            <Typography color="text.secondary">No events found.</Typography>
          ) : (
            <Grid container spacing={3}>
              {events.map((event) => (
                <Grid key={event.id} size={{ xs: 12, sm: 6, md: 4 }}>
                  <EventCard event={event} />
                </Grid>
              ))}
            </Grid>
          )}

          {!isFiltered && page && page.totalPages > 1 && (
            <Box sx={{ display: 'flex', justifyContent: 'center', mt: 4 }}>
              <Pagination
                count={page.totalPages}
                page={page.number + 1}
                onChange={handlePageChange}
                color="primary"
              />
            </Box>
          )}
        </>
      )}
    </>
  );
}
