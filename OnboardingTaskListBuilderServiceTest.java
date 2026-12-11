console.log(
  'CCI completion',
  'policy:', policyCount,
  'snapshotIds:', JSON.stringify(
    this.snapshotClients().map(client => client.thirdPartyId),
  ),
  'holderCounts:', JSON.stringify([...counts.entries()]),
);
