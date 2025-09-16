package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
            Laptop laptop = new Laptop();
            laptop.setId(1);
            laptop.setModel("Rog");
            laptop.setBrand("asus");
            laptop.setRam(6);


            Laptop laptop2 = new Laptop();
            laptop2.setId(2);
            laptop2.setModel("Dell");
            laptop2.setBrand("Xps");
            laptop2.setRam(16);

            Laptop laptop3 = new Laptop();
            laptop3.setId(3);
            laptop3.setModel("Pavillion");
            laptop3.setBrand("HP");
            laptop3.setRam(16);

            Laptop laptop4 = new Laptop();
            laptop4.setId(4);
            laptop4.setModel("ProBook");
            laptop4.setBrand("HP");
            laptop4.setRam(16);

            Alien a1 = new Alien();
            a1.setAid(101);
            a1.setAname("Lakshya");
            a1.setTech("java");

            Alien a2 = new Alien();
            a2.setAid(102);
            a2.setAname("David");
            a2.setTech("c++");

            Alien a3 = new Alien();
            a3.setAid(103);
            a3.setAname("vikir");
            a3.setTech("c");

            Alien a4 = new Alien();
            a4.setAid(104);
            a4.setAname("sol");
            a4.setTech("solidity");


            a1.setLaptops(Arrays.asList(laptop));
            a2.setLaptops(Arrays.asList(laptop2));
            a3.setLaptops(Arrays.asList(laptop3));
            a4.setLaptops(Arrays.asList(laptop4));







        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Alien.class)
                .addAnnotatedClass(Laptop.class)
                .configure("hibernate.cfg.xml ")
                .buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();
        session.persist(laptop);
        session.persist(laptop2);
        session.persist(laptop3);
        session.persist(laptop4);


        session.persist(a1);
        session.persist(a2);
        session.persist(a3);
        session.persist(a4);


        System.out.println(a1);
        tx.commit();

        session.close();
        Session session1 = sf.openSession();
        Alien alien = session1.find(Alien.class, 101);
        System.out.println(alien);
        sf.close();



    }
}
//#Insertion
//        Transaction transaction = session.beginTransaction();
//        session.persist(s1);
//        transaction.commit();