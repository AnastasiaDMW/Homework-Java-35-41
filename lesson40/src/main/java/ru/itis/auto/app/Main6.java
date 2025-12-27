package ru.itis.auto.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import ru.itis.auto.entity.User;

public class Main6 {
    public static void main(String[] args) {
        try (SessionFactory factory = new Configuration().configure("hibernate/hibernate.cfg.xml").buildSessionFactory()) {
            Session session = factory.openSession();

            Transaction transaction = session.beginTransaction();

            User ivan = session.find(User.class, 5L); //persistent
            session.delete(ivan);

            ivan.setName("Kolya");
            transaction.commit();
            session.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
