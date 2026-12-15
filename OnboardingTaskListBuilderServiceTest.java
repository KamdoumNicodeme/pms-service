const saved =
  this.changes()[`${this.entityId()}:${id}`];

const isTypedValue =
  saved?.source === 'clip' && saved.value != null;

const savedResolution: Resolution = saved
  ? {
      ...fallback,
      source: isTypedValue
        ? 'manual'
        : saved.source ?? fallback.source,
      value: isTypedValue
        ? saved.value!
        : saved.source
          ? values[saved.source] ?? null
          : fallback.value,
      reason: saved.reason ?? '',
      comment: saved.comment ?? '',
      reviewed: saved.reviewed === true,
    }
  : fallback;

const resolution: Resolution =
  overrides.get(id) ?? savedResolution;
