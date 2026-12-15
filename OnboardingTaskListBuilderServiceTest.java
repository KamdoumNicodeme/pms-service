private applyEmailChange(
  client: IThirdParty,
  id: string,
  resolution: Resolution
): void {
  // Valeur précédemment saisie avec « Type another value ».
  // this.appliedChanges() lit les changements du dernier GET.
  const changeKey = `${client.thirdPartyId}:${id}`;
  const previousTypedValue =
    this.appliedChanges()[changeKey]?.value ?? null;

  client.emails ??= [];

  if (previousTypedValue) {
    client.emails = client.emails.filter(
      (item: IEmail) =>
        item.email.trim().toLowerCase() !==
        previousTypedValue.trim().toLowerCase()
    );
  }

  const newValue = this.nullableStringValue(resolution.value);

  // « CLASS (Current): no value » : l'ancienne saisie est retirée,
  // aucune nouvelle valeur n'est ajoutée.
  if (!newValue) return;

  const prefix = 'emails:';
  const originalValue = id.startsWith(prefix)
    ? id.slice(prefix.length)
    : id;

  const originalEntry = client.emails.find(
    (item: IEmail) => item.email === originalValue
  );

  if (originalEntry) {
    originalEntry.email = newValue;
    return;
  }

  // La valeur d'origine peut appartenir seulement à Connect.
  // On ajoute alors la valeur choisie au client CCI.
  if (!client.emails.some(
    (item: IEmail) =>
      item.email.trim().toLowerCase() ===
      newValue.trim().toLowerCase()
  )) {
    client.emails.push({ email: newValue } as IEmail);
  }
}
