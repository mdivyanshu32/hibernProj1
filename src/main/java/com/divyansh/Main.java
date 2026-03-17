package com.divyansh;

import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.Transaction;

public class Main {
    public static void main(String[] args) {

        Laptop l1 = new Laptop();
        l1.setLid(1);
        l1.setBrand("Samsung");
        l1.setModel("Galaxybook");
        l1.setRam(16);

        Alien a1 = new Alien();
        a1.setAid(101);
        a1.setAname("System");
        a1.setTech("Java");
        a1.setLaptop(l1);

        /*Configuration cfg = new Configuration();
        cfg.addAnnotatedClass(Student.class);
        cfg.configure();*/

        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(com.divyansh.Alien.class)
                .addAnnotatedClass(com.divyansh.Laptop.class)
                .buildSessionFactory();

        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(l1);
        session.persist(a1);
        //session.remove(s1);
        transaction.commit();
        Alien a2 = session.find(Alien.class, 101);
        /*session.beginTransaction();
        session.persist(s1);*/
        //session.getTransaction().commit();
        //System.out.println(s2);
        session.close();
        sf.close();
        System.out.println(a2);
    }
}
