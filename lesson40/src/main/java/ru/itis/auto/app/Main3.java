package ru.itis.auto.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import ru.itis.auto.entity.User;

public class Main3 {
    public static void main(String[] args) {
        try (SessionFactory factory = new Configuration().configure("hibernate/hibernate.cfg.xml").buildSessionFactory()) {
            Session session = factory.openSession();

            User ivan = session.find(User.class, 5L); //persistent
            System.out.println("Hello");

            User ivan2 = session.find(User.class, 5L);

            System.out.println(ivan == ivan2);

            session.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
