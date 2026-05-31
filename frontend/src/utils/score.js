export function normalizeScore(score) {
  const numeric = Number(score);
  if (!Number.isFinite(numeric) || numeric <= 0) return 0;
  const normalized = numeric > 10 ? numeric / 10 : numeric;
  return Math.min(10, Math.round(normalized * 10) / 10);
}

export function formatScore(score) {
  const normalized = normalizeScore(score);
  return normalized > 0 ? normalized.toFixed(1) : '-';
}

