package com.klef.fsad.exam.HibernateHQL;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = null;

        try {
            // I. INSERT using persistent object
            tx = session.beginTransaction();

            Ticket t1 = new Ticket("Network Issue", new Date(), "Open", "Unable to connect to VPN", "High");
            Ticket t2 = new Ticket("Printer Error", new Date(), "Pending", "Printer not responding", "Medium");
            Ticket t3 = new Ticket("Software Bug", new Date(), "Closed", "Application crashes", "Low");

            session.save(t1);
            session.save(t2);
            session.save(t3);

            tx.commit();
            System.out.println("Records inserted successfully!");

            // II. UPDATE Name and Status by ID using HQL positional parameters
            tx = session.beginTransaction();

            String hql = "UPDATE Ticket SET name = ?1, status = ?2 WHERE id = ?3";
            Query<?> q = session.createQuery(hql);
            q.setParameter(1, "Network Issue - Resolved");
            q.setParameter(2, "Closed");
            q.setParameter(3, t1.getId());

            int rows = q.executeUpdate();
            tx.commit();
            System.out.println(rows + " record(s) updated successfully!");

            // SELECT ALL
            List<Ticket> list = session.createQuery("FROM Ticket", Ticket.class).getResultList();
            System.out.println("\n--- All Ticket Records ---");
            for (Ticket t : list) {
                System.out.println(t);
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }
}
