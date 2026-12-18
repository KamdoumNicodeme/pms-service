import { computed } from '@angular/core';

// À la place de l'ancien STATUS_NAMES
const STATUS_NAMES: Record<string, string> = {
  WITH_PENDING_REASON: 'With pending reason',
  PENDING_REASON: 'With pending reason',
  BREACHED: 'Breached',
  WARNING: 'At limit',
  AT_LIMIT: 'At limit',
  ON_TRACK: 'OK',
  OK: 'OK',
};
