package com.ek.animal_walks.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "dogs")
public class Dog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;

    @Column()
    String name;

    @OneToMany(mappedBy = "dog", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    List<Walk> walks = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Optional sync helpers
    public void addWalk(Walk walk) {
        walks.add(walk);
        walk.setDog(this);
    }

    public void removeWalk(Walk walk) {
        walks.remove(walk);
        walk.setDog(null);
    }

}
