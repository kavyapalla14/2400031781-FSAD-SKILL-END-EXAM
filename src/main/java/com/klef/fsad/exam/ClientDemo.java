package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        // INSERT
        Transaction tx = session.beginTransaction();

        Shipment s = new Shipment();
        s.setId(1);
        s.setName("Order1");
        s.setDate(new Date());
        s.setStatus("Shipped");

        session.save(s);

        tx.commit();
        System.out.println("Inserted");

        // DELETE using HQL
        session.beginTransaction();

        Query q = session.createQuery("delete from Shipment where id = :sid");
        q.setParameter("sid", 1);

        int res = q.executeUpdate();

        session.getTransaction().commit();
        System.out.println("Deleted rows: " + res);

        session.close();
        sf.close();
    }
}
