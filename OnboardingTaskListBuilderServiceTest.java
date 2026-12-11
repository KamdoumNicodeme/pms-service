private resolutionFromSavedChange(
  id: string,
  values: Readonly<Record<ComparisonSourceId, string | null>>,
  fallback: Resolution,
): Resolution {
  // Un Apply non sauvegardé doit rester prioritaire.
  const currentOverride = this.overrides().get(id);
  if (currentOverride) {
    return currentOverride;
  }

  const entityId = this.entityId();
  const saved = entityId
    ? this.changes()[`${entityId}:${id}`]
    : undefined;

  if (!saved) {
    return fallback;
  }

  const source: Resolution['source'] =
    saved.source === 'CLIENT_PORTAL'
      ? 'portal'
      : saved.source === 'CORE_SYSTEM'
        ? 'core'
        : 'manual';

  const value =
    source === 'manual'
      ? values.clip
      : values[source];

  return {
    source,
    value,
    reason: saved.reason ?? '',
    comment: saved.comment ?? '',
    reviewed: true,
  };
}
