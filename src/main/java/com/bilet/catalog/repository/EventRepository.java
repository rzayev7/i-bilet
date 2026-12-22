package com.bilet.catalog.repository;

import com.bilet.catalog.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
