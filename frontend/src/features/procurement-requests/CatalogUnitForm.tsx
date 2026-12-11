import { useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { Button } from '@/components/ui/Button';
import { catalogUnitFormSchema, type CatalogUnitFormValues } from './catalogUnitSchema';

interface CatalogUnitFormProps {
  defaultTenantId: string;
  onSubmitValues: (values: CatalogUnitFormValues) => Promise<void> | void;
  isSubmitting?: boolean;
}

export function CatalogUnitForm({
  defaultTenantId,
  onSubmitValues,
  isSubmitting = false,
}: CatalogUnitFormProps) {
  const {
    register,
    handleSubmit,
    formState: { errors },
  } = useForm<CatalogUnitFormValues>({
    resolver: zodResolver(catalogUnitFormSchema),
    defaultValues: {
      tenantId: defaultTenantId,
      code: '',
      name: '',
    },
  });

  return (
    <form onSubmit={handleSubmit(onSubmitValues)} className="space-y-4 rounded-lg border border-slate-200 bg-white p-5">
      <div>
        <label htmlFor="tenantId" className="block text-sm font-medium text-slate-700">
          Tenant ID
        </label>
        <input
          id="tenantId"
          type="text"
          {...register('tenantId')}
          className="mt-1 w-full rounded-md border border-slate-300 px-3 py-2 text-sm"
        />
        {errors.tenantId && <p className="mt-1 text-xs text-red-600">{errors.tenantId.message}</p>}
      </div>

      <div>
        <label htmlFor="code" className="block text-sm font-medium text-slate-700">
          Unit Code
        </label>
        <input
          id="code"
          type="text"
          placeholder="KG"
          {...register('code')}
          className="mt-1 w-full rounded-md border border-slate-300 px-3 py-2 text-sm"
        />
        {errors.code && <p className="mt-1 text-xs text-red-600">{errors.code.message}</p>}
      </div>

      <div>
        <label htmlFor="name" className="block text-sm font-medium text-slate-700">
          Unit Name
        </label>
        <input
          id="name"
          type="text"
          placeholder="Kilogram"
          {...register('name')}
          className="mt-1 w-full rounded-md border border-slate-300 px-3 py-2 text-sm"
        />
        {errors.name && <p className="mt-1 text-xs text-red-600">{errors.name.message}</p>}
      </div>

      <Button type="submit" disabled={isSubmitting}>
        {isSubmitting ? 'Saving...' : 'Register Catalog Unit'}
      </Button>
    </form>
  );
}
