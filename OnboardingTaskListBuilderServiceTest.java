private pairListEntries(
  field: ComparisonListFieldDto
): readonly PairedEntry[] {
  if (field.key !== 'emails' && field.key !== 'phone-numbers') {
    return pairEntries(field);
  }

  const originalPairs = pairEntries(field);
  const replacementToOriginalKey = new Map<string, string>();

  for (const paired of originalPairs) {
    const id = `${field.key}:${paired.key}`;
    const localResolution = this.overrides().get(id);
    const savedChange =
      this.changes()[`${this.entityId()}:${id}`];

    const replacementValue =
      localResolution?.source === 'manual'
        ? localResolution.value
        : savedChange?.source === 'clip'
          ? savedChange.value
          : null;

    if (!replacementValue) continue;

    const replacementKey = replacementValue.trim().toLowerCase();
    const originalKey = paired.key.trim().toLowerCase();

    if (replacementKey !== originalKey) {
      replacementToOriginalKey.set(replacementKey, paired.key);
    }
  }

  if (replacementToOriginalKey.size === 0) {
    return originalPairs;
  }

  // On ne change que les clés utilisées pour la comparaison.
  // Les objets CLIP sauvegardés ne sont pas modifiés.
  const comparisonField: ComparisonListFieldDto = {
    ...field,
    values: {
      ...field.values,
      clip: field.values.clip.map(entry => {
        const originalKey = replacementToOriginalKey.get(
          entry.key.trim().toLowerCase()
        );

        return originalKey
          ? { ...entry, key: originalKey }
          : entry;
      }),
    },
  };

  return pairEntries(comparisonField);
}
