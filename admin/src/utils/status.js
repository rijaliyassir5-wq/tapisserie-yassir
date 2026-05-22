import { API_URL } from '../api/client.js';

export const REQUEST_STATUS = {
  PENDING:     { label: 'En attente',   color: 'warning' },
  VALIDATED:   { label: 'Validée',      color: 'info' },
  IN_DELIVERY: { label: 'En livraison', color: 'primary' },
  COMPLETED:   { label: 'Terminée',     color: 'success' },
};

export const OFFER_STATUS = {
  SENT:     { label: 'Envoyée',  color: 'info' },
  ACCEPTED: { label: 'Acceptée', color: 'success' },
  REJECTED: { label: 'Refusée',  color: 'error' },
};

export const ROOM_TYPES = ['salon', 'chambre', 'cuisine', 'bureau'];

/** Uploaded URLs are already absolute (built by the backend); guard relative ones just in case. */
export function imageUrl(url) {
  if (!url) return null;
  return url.startsWith('http') ? url : `${API_URL}${url}`;
}
