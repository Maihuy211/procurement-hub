package com.procurementhub.procurement.infrastructure.persistence.repository;

import com.procurementhub.procurement.infrastructure.persistence.entity.CatalogUnitJpaEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataCatalogUnitRepository extends JpaRepository<CatalogUnitJpaEntity, UUID> {
    boolean existsByTenantIdAndCode(UUID tenantId, String code);
    List<CatalogUnitJpaEntity> findAllByTenantIdOrderByCodeAsc(UUID tenantId);
}
