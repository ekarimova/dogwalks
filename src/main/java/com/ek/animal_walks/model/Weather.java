package com.ek.animal_walks.model;

import jakarta.persistence.*;

@Entity
@Table(name = "weather")
public class Weather {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String description;

    private Double temperature;

    @OneToOne(mappedBy = "weather", fetch = FetchType.LAZY)
    private WalkDay walkDay;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public WalkDay getWalkDay() {
        return walkDay;
    }

    public void setWalkDay(WalkDay walkDay) {
        this.walkDay = walkDay;
    }
}
