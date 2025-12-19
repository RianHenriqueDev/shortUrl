package com.rianhenrique.shortUrl.repositories;

import com.rianhenrique.shortUrl.entities.AcessLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AcessLogRepository extends JpaRepository<AcessLogEntity,Long> {

}
