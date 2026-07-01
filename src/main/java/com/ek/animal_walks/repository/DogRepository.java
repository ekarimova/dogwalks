package com.ek.animal_walks.repository;

import com.ek.animal_walks.model.Dog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public interface DogRepository extends JpaRepository<Dog, String> {
    ArrayList<Dog> findByName(String name);
    ArrayList<Dog> findByNameContainingIgnoreCase(String name);

}
