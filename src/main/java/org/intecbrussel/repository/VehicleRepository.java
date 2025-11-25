package org.intecbrussel.repository;

import org.intecbrussel.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    // CRUD methods auto beschikbaar
}
