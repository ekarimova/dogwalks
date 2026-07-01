package com.ek.animal_walks.controller;

import com.ek.animal_walks.model.Dog;
import com.ek.animal_walks.repository.DogRepository;
import com.ek.animal_walks.service.AnimalWalksService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dogs")
public class DogWalksController {

    @Autowired
    private DogRepository dogRepo;

    @Autowired
    private AnimalWalksService animalWalksService;

    @GetMapping
    public ResponseEntity<List<Dog>> getAllDogs() {
        List<Dog> dogs = animalWalksService.findAllStream().toList();
        return ResponseEntity.ok(dogs);
    }

    @Operation(summary = "Get dog by ID", description = "Returns dog details")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Dog found"),
            @ApiResponse(responseCode = "404", description = "Dog not found")
    })
    @GetMapping("/{id}")
    public Dog getDog(@PathVariable String id) {
        return dogRepo.findById(id).orElseThrow(() -> new EntityNotFoundException("Dog not found: " + id));
    }

    @PostMapping
    public Dog createDog(@RequestBody Dog dog) {
        return dogRepo.save(dog);
    }

    @PutMapping("/{id}")
    public Dog updateDog(@PathVariable String id, @RequestBody Dog dog) {
        dog.setId(id);
        return dogRepo.save(dog);
    }

    @DeleteMapping("/{id}")
    public void deleteDog(@PathVariable String id) {
        dogRepo.deleteById(id);
    }
}
