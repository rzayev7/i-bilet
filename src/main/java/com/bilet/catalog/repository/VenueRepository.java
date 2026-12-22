package com.bilet.catalog.repository;

import com.bilet.catalog.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface VenueRepository extends JpaRepository<Venue, UUID> {
}
