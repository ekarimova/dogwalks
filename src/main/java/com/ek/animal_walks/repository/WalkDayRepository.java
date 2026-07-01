package com.ek.animal_walks.repository;

import com.ek.animal_walks.model.WalkDay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WalkDayRepository extends JpaRepository<WalkDay, String> {
}
