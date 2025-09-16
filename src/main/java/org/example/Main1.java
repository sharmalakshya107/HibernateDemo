package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import org.hibernate.query.Query;
import java.util.Arrays;
import java.util.List;

public class Main1{
    public static void main(String[] args) {







        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Alien.class)
                .addAnnotatedClass(Laptop.class)
                .configure()
                .buildSessionFactory();
        Session session = sf.openSession();
        //select * from laptop where ram=32 -> SQL
        //from Laptop where ram =32

        Query query=session.createQuery("from Laptop where ram =16");
        List<Laptop> laptops = query.getResultList();
//        Laptop l1 = session.find(Laptop.class, 1);
        System.out.println(laptops);

        session.close();

        sf.close();



    }
}
//#Insertion
//        Transaction transaction = session.beginTransaction();
//        session.persist(s1);
//        transaction.commit();