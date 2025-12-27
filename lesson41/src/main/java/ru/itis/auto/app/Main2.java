package ru.itis.auto.app;

import jakarta.persistence.EntityManager;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import ru.itis.auto.entities.User;

public class Main2 {
    public static void main(String[] args) {
        EntityManager entityManager = null;

        try (SessionFactory factory = new Configuration().configure("hibernate/hibernate.cfg.xml").buildSessionFactory()) {
            entityManager = factory.createEntityManager();

            User user = entityManager.createQuery("from User user where user.name = 'Vlad'", User.class).getSingleResult();
            System.out.println(user);

            entityManager.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
