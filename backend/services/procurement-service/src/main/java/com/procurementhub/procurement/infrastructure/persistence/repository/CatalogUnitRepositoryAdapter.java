package com.procurementhub.procurement.infrastructure.persistence.repository;

import com.procurementhub.procurement.domain.model.CatalogUnit;
import com.procurementhub.procurement.domain.model.TenantId;
import com.procurementhub.procurement.domain.port.CatalogUnitRepository;
import com.procurementhub.procurement.infrastructure.persistence.entity.CatalogUnitJpaEntity;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class CatalogUnitRepositoryAdapter implements CatalogUnitRepository {

    private final SpringDataCatalogUnitRepository jpaRepository;

    public CatalogUnitRepositoryAdapter(SpringDataCatalogUnitRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public CatalogUnit save(CatalogUnit unit) {
        var entity = new CatalogUnitJpaEntity(
                unit.id(),
                unit.tenantId().value(),
                unit.code(),
                unit.name(),
                unit.active(),
                unit.createdAt()
        );
        var saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public boolean existsByTenantIdAndCode(TenantId tenantId, String code) {
        return jpaRepository.existsByTenantIdAndCode(tenantId.value(), code);
    }

    @Override
    public List<CatalogUnit> findAllByTenantId(TenantId tenantId) {
        return jpaRepository.findAllByTenantIdOrderByCodeAsc(tenantId.value()).stream()
                .map(this::toDomain)
                .toList();
    }

    private CatalogUnit toDomain(CatalogUnitJpaEntity e) {
        return new CatalogUnit(e.getId(), new TenantId(e.getTenantId()), e.getCode(), e.getName(), e.isActive(), e.getCreatedAt());
    }
}
