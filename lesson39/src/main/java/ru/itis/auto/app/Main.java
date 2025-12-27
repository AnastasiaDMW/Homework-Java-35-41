package ru.itis.auto.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import ru.itis.auto.entity.Car;
import ru.itis.auto.entity.User;


public class Main {
    public static void main(String[] args) {
        try (SessionFactory factory = new Configuration().configure("hibernate/hibernate.cfg.xml").buildSessionFactory()) {
            Session session = factory.openSession();

            Transaction transaction = session.beginTransaction();
            User marsel = session.find(User.class, 4L);
//            User marsel = new User("Marsel");

            Car bugatti = new Car("Bugatti");
            Car mercedes = new Car("Mercedes");

            marsel.addCar(bugatti);
            marsel.addCar(mercedes);

            session.save(marsel);
            transaction.commit();
            session.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
