import { render, screen } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { describe, expect, it } from 'vitest';
import { AppProviders } from '@/app/providers/AppProviders';
import { AppRoutes } from './AppRouter';

describe('AppRouter', () => {
  it('renders Procurement Hub navigation shell on /procurement/units', () => {
    render(
      <AppProviders>
        <MemoryRouter initialEntries={['/procurement/units']}>
          <AppRoutes />
        </MemoryRouter>
      </AppProviders>,
    );

    expect(screen.getByText('Procurement Hub')).toBeInTheDocument();
    expect(screen.getByText(/Catalog Units \(SVC-03 Foundation\)/i)).toBeInTheDocument();
  });
});
