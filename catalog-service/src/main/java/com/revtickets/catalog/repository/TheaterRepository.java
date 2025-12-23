package com.revtickets.catalog.repository;

import com.revtickets.catalog.model.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface TheaterRepository extends JpaRepository<Theater, Long> {
    Optional<Theater> findByName(String name);
    List<Theater> findByIsActiveTrue();
    List<Theater> findByCity(String city);
}
