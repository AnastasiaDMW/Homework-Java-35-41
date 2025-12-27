package ru.itis.auto.app;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import jakarta.persistence.EntityManager;
import ru.itis.auto.entities.Car;
import ru.itis.auto.entities.ParkingPlace;
import ru.itis.auto.entities.User;

public class Main {
    public static void main(String[] args) {
        EntityManager entityManager = null;

        try (SessionFactory factory = new Configuration().configure("hibernate/hibernate.cfg.xml").buildSessionFactory()) {
            entityManager = factory.createEntityManager();
            entityManager.getTransaction().begin();

            User marsel = new User("Marsel");
            User vlad = new User("Vlad");

            Car bmw = new Car("BMW");
            Car niva = new Car("Niva");

            ParkingPlace garage = new ParkingPlace("Garage");
            ParkingPlace tor = new ParkingPlace("Tor");

            marsel.addCar(bmw);
            vlad.addCar(niva);

            bmw.getParkingPlaces().add(garage);
            bmw.getParkingPlaces().add(tor);

            niva.getParkingPlaces().add(garage);
            niva.getParkingPlaces().add(tor);

            entityManager.persist(marsel);
            entityManager.persist(vlad);

            entityManager.getTransaction().commit();
            entityManager.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
