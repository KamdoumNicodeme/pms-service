describe('Maiden name visibility', () => {
  it('shows maiden name between nationalities and marital status when title is MAD', () => {
    store.initialize(sectionWithTitleMAD, entityId, {});

    const keys = store.rows().map(row => row.key);

    expect(keys).toContain('maiden-name');
    expect(keys.indexOf('nationalities')).toBeLessThan(
      keys.indexOf('maiden-name'),
    );
    expect(keys.indexOf('maiden-name')).toBeLessThan(
      keys.indexOf('marital-status'),
    );
  });

  it('hides maiden name for another title', () => {
    store.initialize(sectionWithTitleMR, entityId, {});

    expect(store.rows().map(row => row.key))
      .not.toContain('maiden-name');
  });

  it('updates visibility after applying a new title', () => {
    store.initialize(sectionWithTitleMR, entityId, {});

    store.apply('title', {
      source: 'manual',
      value: 'MAD',
      reason: '',
      comment: '',
    });

    expect(store.rows().map(row => row.key))
      .toContain('maiden-name');
  });
});
