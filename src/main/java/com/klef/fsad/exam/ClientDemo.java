package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Library.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        // INSERT RECORD
        Transaction tx = session.beginTransaction();

        Library lib = new Library();
        lib.setName("Central Library");
        lib.setDescription("Main university library");
        lib.setDate(new Date());
        lib.setStatus("Active");

        session.save(lib);

        tx.commit();
        System.out.println("Record Inserted Successfully");

        // DELETE RECORD
        Transaction tx2 = session.beginTransaction();

        int deleteId = 1; // change id if needed
        Library l = session.get(Library.class, deleteId);

        if(l != null)
        {
            session.delete(l);
            System.out.println("Record Deleted Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        tx2.commit();

        session.close();
        factory.close();
    }
}