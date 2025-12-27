package ru.itis.auto.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import ru.itis.auto.entity.User;

public class Main2 {
    public static void main(String[] args) {
        try (SessionFactory factory = new Configuration().configure("hibernate/hibernate.cfg.xml").buildSessionFactory()) {
            Session session = factory.openSession();

            User ivan = new User("Ivan"); //transient - не сохранен в бд, нет id, session о нем не знает

            session.save(ivan); //persistent - связан с сессией и все его изменения будут отслеживаться hibernate

            session.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
