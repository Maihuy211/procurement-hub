import { useMutation, useQuery } from '@tanstack/react-query';
import { apiRequest } from '@/services/apiClient';
import type { CatalogUnitFormValues } from './catalogUnitSchema';

export interface CatalogUnitDto {
  id: string;
  tenantId: string;
  code: string;
  name: string;
  active: boolean;
  createdAt: string;
}

export function useCatalogUnits(tenantId: string) {
  return useQuery({
    queryKey: ['procurement', 'units', tenantId],
    queryFn: () => apiRequest<CatalogUnitDto[]>(`/procurement/units?tenantId=${encodeURIComponent(tenantId)}`),
    retry: false,
  });
}

export function useRegisterCatalogUnit() {
  return useMutation({
    mutationFn: (payload: CatalogUnitFormValues) =>
      apiRequest<CatalogUnitDto>('/procurement/units', {
        method: 'POST',
        body: JSON.stringify(payload),
      }),
  });
}
