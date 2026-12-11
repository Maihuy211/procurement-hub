package com.procurementhub.procurement.domain.port;

import com.procurementhub.procurement.domain.model.OutboxRecord;

public interface OutboxRepository {
    void save(OutboxRecord record);
}
