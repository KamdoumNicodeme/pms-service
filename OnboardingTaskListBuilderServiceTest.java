 function completeButton(): HTMLButtonElement {
    const buttons = Array.from(
      fixture.nativeElement.querySelectorAll('button'),
    ) as HTMLButtonElement[];

    const button = buttons.find(
      item => item.textContent?.trim() === 'Complete',
    );

    if (!button) {
      throw new Error('Complete button not found');
    }

    return button;
  }
