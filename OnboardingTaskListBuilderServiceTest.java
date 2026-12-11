export function pairEntries(
  field: ComparisonListFieldDto,
): readonly PairedEntry[] {
  type PairAccumulator = {
    label: string;
    values: Record<ComparisonSourceId, string | null>;
    fields: Record<
      ComparisonSourceId,
      readonly ComparisonEntryFieldDto[] | null
    >;
    sources: Set<ComparisonSourceId>;
  };

  const paired = new Map<string, PairAccumulator>();

  // Un seul email par source : les adresses avant/après représentent
  // la même entrée, même si leur valeur et leur clé ont changé.
  const singleEmail =
    field.key === 'emails' &&
    COMPARISON_SOURCES.every(
      source => field.values[source.id].length <= 1,
    );

  // Conserver autant que possible la clé de l'entrée initiale.
  const singleEmailKey =
    field.values.snapshot[0]?.key ??
    field.values.portal[0]?.key ??
    field.values.core[0]?.key ??
    field.values.clip[0]?.key;

  const register = (
    source: ComparisonSourceId,
    entry: ComparisonEntryDto,
  ): void => {
    const key =
      singleEmail && singleEmailKey
        ? singleEmailKey
        : entry.key;

    const existing = paired.get(key);

    if (existing) {
      existing.values[source] = entry.value ?? null;
      existing.fields[source] = entry.fields ?? null;
      existing.sources.add(source);
      existing.label ||= entry.label ?? '';
      return;
    }

    paired.set(key, {
      label: entry.label ?? '',
      values: {
        snapshot: null,
        portal: null,
        core: null,
        clip: null,
        [source]: entry.value ?? null,
      } as Record<ComparisonSourceId, string | null>,
      fields: {
        snapshot: null,
        portal: null,
        core: null,
        clip: null,
        [source]: entry.fields ?? null,
      },
      sources: new Set<ComparisonSourceId>([source]),
    });
  };

  for (const source of COMPARISON_SOURCES.map(source => source.id)) {
    for (const entry of field.values[source]) {
      register(source, entry);
    }
  }

  return [...paired.entries()]
    .filter(([, entry]) =>
      !isBlank(entry.values.snapshot) ||
      !isBlank(entry.values.portal) ||
      !isBlank(entry.values.core) ||
      !isBlank(entry.values.clip) ||
      entry.fields.snapshot !== null ||
      entry.fields.portal !== null ||
      entry.fields.core !== null ||
      entry.fields.clip !== null,
    )
    .map(([key, entry]) => ({
      key,
      label: entry.label,
      values: entry.values,
      fields: entry.fields,
      sources: entry.sources,
    }));
}
