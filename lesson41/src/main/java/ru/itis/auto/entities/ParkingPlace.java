package ru.itis.auto.entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "parking_place")
public class ParkingPlace {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String place;

    @ManyToMany(mappedBy = "parkingPlaces")
    private Set<Car> cars = new HashSet<>();

    public ParkingPlace(String place) {
        this.place = place;
    }

    public Long getId() {
        return id;
    }

    public String getPlace() {
        return place;
    }

    public Set<Car> getCars() {
        return cars;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        ParkingPlace that = (ParkingPlace) o;
        return Objects.equals(id, that.id) && Objects.equals(place, that.place);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(id);
        result = 31 * result + Objects.hashCode(place);
        return result;
    }
}
