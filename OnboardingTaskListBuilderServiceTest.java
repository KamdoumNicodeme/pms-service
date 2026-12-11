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

  const oldEmail =
    field.key === 'emails' && field.values.snapshot.length === 1
      ? field.values.snapshot[0]
      : undefined;

  const portalEmail =
    field.values.portal.length === 1
      ? field.values.portal[0]
      : undefined;

  const coreEmail =
    field.values.core.length === 1
      ? field.values.core[0]
      : undefined;

  const currentEmail = portalEmail ?? coreEmail;

  const pairReplacedEmail =
    oldEmail !== undefined &&
    currentEmail !== undefined &&
    field.values.portal.length <= 1 &&
    field.values.core.length <= 1 &&
    (portalEmail === undefined ||
      portalEmail.key === currentEmail.key) &&
    (coreEmail === undefined ||
      coreEmail.key === currentEmail.key);

  const register = (
    source: ComparisonSourceId,
    entry: ComparisonEntryDto,
  ): void => {
    const key =
      pairReplacedEmail && entry.key === currentEmail?.key
        ? oldEmail?.key ?? entry.key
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
