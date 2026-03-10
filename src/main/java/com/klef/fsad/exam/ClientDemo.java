package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

       
        Transaction tx = session.beginTransaction();

        Booking b1 = new Booking();
        b1.setName("Ram Kumar");
        b1.setDate(new Date());
        b1.setStatus("Confirmed");
        b1.setAmount(2500.0);

        Booking b2 = new Booking();
        b2.setName("Anita Sharma");
        b2.setDate(new Date());
        b2.setStatus("Pending");
        b2.setAmount(1800.0);

        session.save(b1);
        session.save(b2);

        tx.commit();

        
        Query query = session.createQuery("from Booking b where ?1=?1");
        query.setParameter(1, 1); // dummy positional parameter, ensures no filtering

        List<Booking> bookings = query.list();
        for (Booking bk : bookings) {
            System.out.println("ID: " + bk.getId() +
                               ", Name: " + bk.getName() +
                               ", Date: " + bk.getDate() +
                               ", Status: " + bk.getStatus() +
                               ", Amount: " + bk.getAmount());
        }

        session.close();
        factory.close();
    }
}
