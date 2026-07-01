package com.ek.animal_walks;

import com.ek.animal_walks.model.Dog;
import com.ek.animal_walks.model.Walk;
import com.ek.animal_walks.model.WalkDay;
import com.ek.animal_walks.model.Weather;
import com.ek.animal_walks.repository.DogRepository;
import com.ek.animal_walks.repository.WalkDayRepository;
import com.ek.animal_walks.repository.WalkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private WalkDayRepository walkDayRepo;

    @Autowired
    private DogRepository dogRepo;

    @Autowired
    private WalkRepository walkRepo;

    @Override
    public void run(String... args) {

        // Step 1: Create dogs
        Dog rex = new Dog();
        rex.setName("Rex");
        rex = dogRepo.save(rex);

        Dog bella = new Dog();
        bella.setName("Bella");
        bella = dogRepo.save(bella);

        // Step 2: Create walk days with weather attached — cascade saves Weather automatically
        Weather sunny = new Weather();
        sunny.setDescription("Sunny");
        sunny.setTemperature(24.0);

        WalkDay monday = new WalkDay();
        monday.setDate(new Date());
        monday.setWeather(sunny);
        monday = walkDayRepo.save(monday);  // saves WalkDay AND Weather in one go

        Weather rainy = new Weather();
        rainy.setDescription("Rainy");
        rainy.setTemperature(12.0);

        WalkDay tuesday = new WalkDay();
        tuesday.setDate(new Date());
        tuesday.setWeather(rainy);
        tuesday = walkDayRepo.save(tuesday);  // saves WalkDay AND Weather in one go

        // Step 3: Create walks and attach dog + walk day
        Walk walk1 = new Walk();
        walk1.setDog(rex);
        walk1.setWalkDay(monday);
        walk1.setDurationInMinutes(30);
        walkRepo.save(walk1);

        Walk walk2 = new Walk();
        walk2.setDog(bella);
        walk2.setWalkDay(monday);
        walk2.setDurationInMinutes(45);
        walkRepo.save(walk2);

        Walk walk3 = new Walk();
        walk3.setDog(rex);
        walk3.setWalkDay(tuesday);
        walk3.setDurationInMinutes(20);
        walkRepo.save(walk3);
    }
}