private applyPhoneChange(
  client: IThirdParty,
  id: string,
  resolution: Resolution
): void {
  const changeKey = `${client.thirdPartyId}:${id}`;
  const previousTypedValue =
    this.appliedChanges()[changeKey]?.value ?? null;

  client.phoneNumbers ??= [];

  if (previousTypedValue) {
    client.phoneNumbers = client.phoneNumbers.filter(
      (item: IPhoneNumber) =>
        item.phoneNumber?.trim() !== previousTypedValue.trim()
    );
  }

  const newValue = this.nullableStringValue(resolution.value);
  if (!newValue) return;

  const prefix = 'phone-numbers:';
  const originalValue = id.startsWith(prefix)
    ? id.slice(prefix.length)
    : id;

  const originalEntry = client.phoneNumbers.find(
    (item: IPhoneNumber) =>
      item.phoneNumber === originalValue
  );

  if (originalEntry) {
    originalEntry.phoneNumber = newValue;
    return;
  }

  if (!client.phoneNumbers.some(
    (item: IPhoneNumber) =>
      item.phoneNumber?.trim() === newValue.trim()
  )) {
    client.phoneNumbers.push({
      phoneNumber: newValue
    } as IPhoneNumber);
  }
}
