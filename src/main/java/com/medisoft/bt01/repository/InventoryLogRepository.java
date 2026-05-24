package com.medisoft.bt01.repository;

import com.medisoft.bt01.model.entity.InventoryLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryLogRepository extends JpaRepository<InventoryLog,Long> {
}
