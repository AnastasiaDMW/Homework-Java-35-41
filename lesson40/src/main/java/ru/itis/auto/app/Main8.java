package ru.itis.auto.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import ru.itis.auto.entity.User;

public class Main8 {
    public static void main(String[] args) {
        User secondMarsel = new User("Vlad");
        secondMarsel.setId(4L);
        try (SessionFactory factory = new Configuration().configure("hibernate/hibernate.cfg.xml").buildSessionFactory()) {
            Session session = factory.openSession();

            User marsel = session.find(User.class, 4L); //persistent

            Transaction transaction = session.beginTransaction();
            marsel.setName("Marsel");

            session.update(secondMarsel); // reattached/persistent

            transaction.commit();
            session.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
