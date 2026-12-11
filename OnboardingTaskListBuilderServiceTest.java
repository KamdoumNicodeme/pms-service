protected readonly canComplete = computed(() => {
  const policyCount = this.policyConflicts();
  const counts = this.holderConflicts();

  console.log('CCI completion', {
    policyCount,
    snapshotIds: this.snapshotClients().map(client => client.thirdPartyId),
    holderCounts: [...counts.entries()],
  });

  if (policyCount !== 0) return false;

  return this.snapshotClients().every(
    client => counts.get(client.thirdPartyId) === 0,
  );
});
