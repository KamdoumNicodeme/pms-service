@mixin section {
  :host {
    display: block;
    min-width: 0;
  }

  details {
    border: 1px solid var(--ip-line);
    border-radius: var(--ip-radius);
    background: var(--ip-surface);
    overflow: hidden;
  }

  summary {
    display: flex;
    align-items: center;
    gap: .625rem;

    padding: .875rem 1rem;

    background: var(--ip-band);
    color: var(--ip-heading);

    font-size: .875rem;
    font-weight: 600;

    cursor: pointer;
    user-select: none;
    list-style: none;

    &::-webkit-details-marker {
      display: none;
    }

    &::before {
      content: '';
      width: 7px;
      height: 7px;
      flex-shrink: 0;

      border-right: 1.5px solid currentColor;
      border-bottom: 1.5px solid currentColor;

      transform: rotate(-45deg);
      transition: transform 150ms ease;
    }

    &:hover {
      background: var(--ip-band-hover);
    }

    &:focus-visible {
      outline: 2px solid var(--ip-heading);
      outline-offset: -2px;
    }
  }

  details[open] {
    > summary {
      border-bottom: 1px solid var(--ip-line);

      &::before {
        transform: rotate(45deg);
      }
    }
  }

  .section-content {
    padding: 1rem;
    min-width: 0;
  }
}
