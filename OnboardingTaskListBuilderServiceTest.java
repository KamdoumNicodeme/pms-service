const savedResolution: Resolution = saved
  ? {
      ...fallback,
      source: isTypedValue
        ? 'manual'
        : saved.source ?? fallback.source,
      value: isTypedValue
        ? saved.value ?? fallback.value
        : saved.source && saved.source !== 'manual'
          ? values[saved.source] ?? null
          : fallback.value,
      reason: saved.reason ?? '',
      comment: saved.comment ?? '',
      reviewed: saved.reviewed === true,
    }
  : fallback;
