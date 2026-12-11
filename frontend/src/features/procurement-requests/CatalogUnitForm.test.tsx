import { fireEvent, render, screen, waitFor } from '@testing-library/react';
import { describe, expect, it, vi } from 'vitest';
import { CatalogUnitForm } from './CatalogUnitForm';

describe('CatalogUnitForm', () => {
  it('displays Zod validation errors when submitted blank', async () => {
    const onSubmit = vi.fn();
    render(
      <CatalogUnitForm
        defaultTenantId="11111111-1111-1111-1111-111111111111"
        onSubmitValues={onSubmit}
      />,
    );

    fireEvent.click(screen.getByRole('button', { name: /register catalog unit/i }));

    await waitFor(() => {
      expect(screen.getByText(/unit code is required/i)).toBeInTheDocument();
      expect(screen.getByText(/unit name must be at least 2 characters/i)).toBeInTheDocument();
    });
    expect(onSubmit).not.toHaveBeenCalled();
  });

  it('submits valid values', async () => {
    const onSubmit = vi.fn().mockResolvedValue(undefined);
    render(
      <CatalogUnitForm
        defaultTenantId="11111111-1111-1111-1111-111111111111"
        onSubmitValues={onSubmit}
      />,
    );

    fireEvent.change(screen.getByLabelText(/unit code/i), { target: { value: 'KG' } });
    fireEvent.change(screen.getByLabelText(/unit name/i), { target: { value: 'Kilogram' } });
    fireEvent.click(screen.getByRole('button', { name: /register catalog unit/i }));

    await waitFor(() => {
      expect(onSubmit).toHaveBeenCalledWith(
        {
          tenantId: '11111111-1111-1111-1111-111111111111',
          code: 'KG',
          name: 'Kilogram',
        },
        expect.anything(),
      );
    });
  });
});
