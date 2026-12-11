package com.procurementhub.procurement.domain.port;

import com.procurementhub.procurement.domain.model.CatalogUnit;
import com.procurementhub.procurement.domain.model.TenantId;
import java.util.List;

public interface CatalogUnitRepository {
    CatalogUnit save(CatalogUnit unit);
    boolean existsByTenantIdAndCode(TenantId tenantId, String code);
    List<CatalogUnit> findAllByTenantId(TenantId tenantId);
}
