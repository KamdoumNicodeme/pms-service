private applyEmailChange(
  client: IThirdParty,
  id: string,
  resolution: Resolution
): void {
  const prefix = 'emails:';
  const previousEmail = id.startsWith(prefix)
    ? id.slice(prefix.length)
    : id;

  const email = client.emails?.find(
    (item: IEmail) => item.email === previousEmail
  );

  if (!email) {
    console.error('Email to replace does not exist', {
      id,
      previousEmail,
      value: resolution.value,
    });
    return;
  }

  if (resolution.source === 'manual') {
    const value = this.nullableStringValue(resolution.value);
    if (!value) return;

    email.email = value;
    return;
  }

  email.email = this.stringValue(resolution.value);
}
