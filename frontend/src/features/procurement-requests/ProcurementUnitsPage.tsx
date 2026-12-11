import { useState } from 'react';
import { CatalogUnitForm } from './CatalogUnitForm';
import { useCatalogUnits, useRegisterCatalogUnit } from './useCatalogUnits';
import { ApiRequestError } from '@/services/apiClient';

const DEFAULT_DEV_TENANT = '11111111-1111-1111-1111-111111111111';

export function ProcurementUnitsPage() {
  const [tenantId] = useState(DEFAULT_DEV_TENANT);
  const unitsQuery = useCatalogUnits(tenantId);
  const registerMutation = useRegisterCatalogUnit();

  return (
    <section className="space-y-6">
      <div>
        <h1 className="text-2xl font-semibold text-slate-900">Catalog Units (SVC-03 Foundation)</h1>
        <p className="mt-1 text-sm text-slate-600">
          Representative TanStack Query + React Hook Form + Zod route targeting /api/v1/procurement/units.
        </p>
      </div>

      <div className="grid gap-6 md:grid-cols-2">
        <CatalogUnitForm
          defaultTenantId={tenantId}
          isSubmitting={registerMutation.isPending}
          onSubmitValues={async (values) => {
            await registerMutation.mutateAsync(values);
            await unitsQuery.refetch();
          }}
        />

        <div className="rounded-lg border border-slate-200 bg-white p-5">
          <h2 className="mb-3 text-sm font-semibold text-slate-800">Registered Units</h2>
          {unitsQuery.isLoading && <p className="text-sm text-slate-500">Loading units...</p>}
          {unitsQuery.isError && (
            <p className="text-sm text-red-600">
              {unitsQuery.error instanceof ApiRequestError
                ? `${unitsQuery.error.code}: ${unitsQuery.error.message}`
                : 'Unable to reach Gateway/SVC-03 in offline mode.'}
            </p>
          )}
          {unitsQuery.data && unitsQuery.data.length === 0 && (
            <p className="text-sm text-slate-500">No units registered for this tenant yet.</p>
          )}
          {unitsQuery.data && unitsQuery.data.length > 0 && (
            <ul className="divide-y divide-slate-200">
              {unitsQuery.data.map((u) => (
                <li key={u.id} className="flex items-center justify-between py-2 text-sm">
                  <span className="font-medium text-slate-900">{u.code}</span>
                  <span className="text-slate-600">{u.name}</span>
                </li>
              ))}
            </ul>
          )}
        </div>
      </div>
    </section>
  );
}
