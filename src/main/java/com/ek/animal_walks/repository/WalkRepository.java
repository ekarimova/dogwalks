package com.ek.animal_walks.repository;

import com.ek.animal_walks.model.Walk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public interface WalkRepository extends JpaRepository<Walk, String> {
    // Walks for a specific animal
    ArrayList<Walk> findByDogId(String dogId);

}