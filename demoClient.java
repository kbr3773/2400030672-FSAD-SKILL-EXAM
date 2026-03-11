package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Ticket t = new Ticket("Movie Booking", "Booked", new Date());
        session.save(t);
        System.out.println("Ticket Inserted");

        String hql = "update Ticket set name=?1, status=?2 where id=?3";
        Query query = session.createQuery(hql);
        query.setParameter(1, "Concert Booking");
        query.setParameter(2, "Confirmed");
        query.setParameter(3, 1);

        int rows = query.executeUpdate();
        System.out.println(rows + " Ticket Updated");

        tx.commit();
        session.close();
        factory.close();
    }
}
