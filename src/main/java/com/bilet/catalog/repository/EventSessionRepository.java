package com.bilet.catalog.repository;

import com.bilet.catalog.entity.EventSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface EventSessionRepository extends JpaRepository<EventSession, UUID> {
}
