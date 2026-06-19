import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import { ThemeProvider, CssBaseline } from '@mui/material';
import theme from './theme';
import Layout from './components/Layout';
import ArtistsPage from './pages/ArtistsPage';
import EventsPage from './pages/EventsPage';
import EventDetailPage from './pages/EventDetailPage';

export default function App() {
  return (
    <ThemeProvider theme={theme}>
      <CssBaseline />
      <BrowserRouter>
        <Routes>
          <Route element={<Layout />}>
            <Route path="/" element={<Navigate to="/events" replace />} />
            <Route path="/artists" element={<ArtistsPage />} />
            <Route path="/events" element={<EventsPage />} />
            <Route path="/events/artist/:artistId" element={<EventsPage />} />
            <Route path="/events/:eventId" element={<EventDetailPage />} />
          </Route>
        </Routes>
      </BrowserRouter>
    </ThemeProvider>
  );
}
