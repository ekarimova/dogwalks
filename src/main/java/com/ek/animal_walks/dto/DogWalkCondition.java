package com.ek.animal_walks.dto;

import java.util.List;

public class DogWalkCondition {
    private String id;
    private String dogName;
    private List<Integer> walkMinutes;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDogName() {
        return dogName;
    }

    public void setDogName(String dogName) {
        this.dogName = dogName;
    }

    public List<Integer> getWalkMinutes() {
        return walkMinutes;
    }

    public void setWalkMinutes(List<Integer> walkMinutes) {
        this.walkMinutes = walkMinutes;
    }
}