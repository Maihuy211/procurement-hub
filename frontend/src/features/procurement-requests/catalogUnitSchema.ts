import { z } from 'zod';

export const catalogUnitFormSchema = z.object({
  tenantId: z.string().uuid('Tenant ID must be a valid UUID'),
  code: z
    .string()
    .trim()
    .min(1, 'Unit code is required')
    .max(32, 'Unit code must be at most 32 characters'),
  name: z
    .string()
    .trim()
    .min(2, 'Unit name must be at least 2 characters')
    .max(120, 'Unit name must be at most 120 characters'),
});

export type CatalogUnitFormValues = z.infer<typeof catalogUnitFormSchema>;
