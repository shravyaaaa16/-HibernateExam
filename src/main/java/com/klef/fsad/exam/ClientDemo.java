package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // INSERT
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Department dept = new Department(
                "CSE",
                "Computer Science Department",
                new Date(),
                "Active"
        );

        session.save(dept);
        tx.commit();
        session.close();

        System.out.println("Inserted ID: " + dept.getId());

        // DELETE
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        Department d = session2.get(Department.class, dept.getId());

        if (d != null) 
        {
            session2.delete(d);
            System.out.println("Deleted ID: " + dept.getId());
        }

        tx2.commit();
        session2.close();
    }
}