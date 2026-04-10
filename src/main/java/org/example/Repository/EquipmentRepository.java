package org.example.Repository;

import org.example.Entity.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipmentRepository extends JpaRepository<Equipment, Long> {


    List<Equipment> findByNameContainingIgnoreCase(String name);

    List<Equipment> findByNumberContainingIgnoreCase(String number);
}
