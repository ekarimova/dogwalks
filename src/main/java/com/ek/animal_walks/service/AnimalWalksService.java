package com.ek.animal_walks.service;

import com.ek.animal_walks.dto.WalkSummaryResponse;
import com.ek.animal_walks.model.Dog;
import com.ek.animal_walks.model.Walk;
import com.ek.animal_walks.model.WalkDay;
import com.ek.animal_walks.model.Weather;
import com.ek.animal_walks.repository.DogRepository;
import com.ek.animal_walks.repository.WalkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;


@Service
public class AnimalWalksService {

    @Autowired
    private WalkRepository walkRepo;

    @Autowired
    private DogRepository dogRepo;

    public Stream<Dog> findAllStream() {
        return dogRepo.findAll().stream();
    }

    public ArrayList<Walk> getWalksForDog(String dogId) {
        return walkRepo.findByDogId(dogId);
    }

    public List<WalkSummaryResponse> getWalkSummaries() {
        return walkRepo.findAll().stream()
                .map(this::toWalkSummary)
                .toList();
    }

    private WalkSummaryResponse toWalkSummary(Walk walk) {
        WalkSummaryResponse dto = new WalkSummaryResponse();
        dto.setWalkId(walk.getId());
        dto.setDurationInMinutes(walk.getDurationInMinutes());

        if (walk.getDog() != null) {
            dto.setDogName(walk.getDog().getName());
        }

        WalkDay walkDay = walk.getWalkDay();
        if (walkDay != null) {
            dto.setDate(walkDay.getDate());
            Weather weather = walkDay.getWeather();
            if (weather != null) {
                dto.setWeatherDescription(weather.getDescription());
                dto.setTemperature(weather.getTemperature());
            }
        }

        return dto;
    }

}