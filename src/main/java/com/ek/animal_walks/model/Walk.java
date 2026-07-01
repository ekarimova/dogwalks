package com.ek.animal_walks.model;

import jakarta.persistence.*;

@Entity
@Table(name="walks")
public class Walk {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private Integer durationInMinutes;

    @ManyToOne
    @JoinColumn(name = "walk_day_id", referencedColumnName = "id")
    private WalkDay walkDay;

    @ManyToOne
    @JoinColumn(name = "dog_id", referencedColumnName = "id")
    private Dog dog;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setDurationInMinutes(Integer durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
    }

    public WalkDay getWalkDay() {
        return walkDay;
    }

    public void setWalkDay(WalkDay walkDay) {
        this.walkDay = walkDay;
    }

    public Dog getDog() {
        return dog;
    }

    public void setDog(Dog dog) {
        this.dog = dog;
    }
}
