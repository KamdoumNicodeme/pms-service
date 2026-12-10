describe('applyMaidenNameVisibility', () => {
  function maidenNameSection(
    salutation: string | null,
  ): ComparisonSectionDto {
    return section(
      scalar('salutation', {
        snapshot: salutation,
        portal: salutation,
        core: salutation,
        clip: salutation,
      }),
      scalar('nationalities', { core: 'DE' }),
      scalar('spouse-name', { core: 'Example name' }),
      scalar('marital-status', { core: 'MAR' }),
    );
  }

  test('shows spouse-name between nationalities and marital-status for MAD', () => {
    load(maidenNameSection('MAD'));

    expect(store.rows().map((row: ComparisonRow) => row.key)).toEqual([
      'salutation',
      'nationalities',
      'spouse-name',
      'marital-status',
    ]);
  });

  test.each(['MR', 'MON', null])(
    'hides spouse-name when salutation is %s',
    (salutation: string | null) => {
      load(maidenNameSection(salutation));

      expect(store.rows().map((row: ComparisonRow) => row.key)).toEqual([
        'salutation',
        'nationalities',
        'marital-status',
      ]);
    },
  );

  test('hides spouse-name when there is no salutation row', () => {
    load(section(
      scalar('nationalities', { core: 'DE' }),
      scalar('spouse-name', { core: 'Example name' }),
      scalar('marital-status', { core: 'MAR' }),
    ));

    expect(store.rows().map((row: ComparisonRow) => row.key)).toEqual([
      'nationalities',
      'marital-status',
    ]);
  });

  test('follows the resolved salutation rather than the source values', () => {
    load(maidenNameSection('MR'));

    store.apply('salutation', {
      source: 'manual',
      value: 'MAD',
      reason: '',
      comment: '',
    });

    expect(store.rows().map((row: ComparisonRow) => row.key)).toEqual([
      'salutation',
      'nationalities',
      'spouse-name',
      'marital-status',
    ]);
  });

  test('hides spouse-name when MAD is resolved to another title', () => {
    load(maidenNameSection('MAD'));

    store.apply('salutation', {
      source: 'manual',
      value: 'MR',
      reason: '',
      comment: '',
    });

    expect(store.rows().map((row: ComparisonRow) => row.key)).toEqual([
      'salutation',
      'nationalities',
      'marital-status',
    ]);
  });
});
