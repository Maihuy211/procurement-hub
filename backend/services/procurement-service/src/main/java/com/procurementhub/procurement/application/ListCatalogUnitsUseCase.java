package com.procurementhub.procurement.application;

import com.procurementhub.procurement.application.RegisterCatalogUnitUseCase.CatalogUnitResult;
import com.procurementhub.procurement.domain.model.TenantId;
import com.procurementhub.procurement.domain.port.CatalogUnitRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ListCatalogUnitsUseCase {

    private final CatalogUnitRepository unitRepository;

    public ListCatalogUnitsUseCase(CatalogUnitRepository unitRepository) {
        this.unitRepository = unitRepository;
    }

    @Transactional(readOnly = true)
    public List<CatalogUnitResult> execute(UUID tenantId) {
        return unitRepository.findAllByTenantId(new TenantId(tenantId)).stream()
                .map(CatalogUnitResult::from)
                .toList();
    }
}
