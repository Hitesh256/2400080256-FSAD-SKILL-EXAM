package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // Create Configuration object
        Configuration cfg = new Configuration();
        cfg.configure();   // automatically reads hibernate.cfg.xml
        cfg.addAnnotatedClass(Booking.class);

        // Build SessionFactory
        SessionFactory sf = cfg.buildSessionFactory();

        // Open Session
        Session session = sf.openSession();

        // Begin Transaction
        Transaction tx = session.beginTransaction();

        // Insert records using persistent objects
        Booking b1 = new Booking(1, "Hitesh", "2026-03-10", "Confirmed");
        Booking b2 = new Booking(2, "Rahul", "2026-03-11", "Pending");

        session.save(b1);
        session.save(b2);

        // Commit transaction
        tx.commit();

        System.out.println("Records Inserted Successfully");

        // HQL Query to view all records
        Query<Booking> q = session.createQuery("from Booking", Booking.class);

        List<Booking> list = q.list();

        System.out.println("\nBooking Records:");

        for(Booking b : list)
        {
            System.out.println("ID: " + b.getId() +
                               " Name: " + b.getName() +
                               " Date: " + b.getDate() +
                               " Status: " + b.getStatus());
        }

        // Close session and factory
        session.close();
        sf.close();
    }
}