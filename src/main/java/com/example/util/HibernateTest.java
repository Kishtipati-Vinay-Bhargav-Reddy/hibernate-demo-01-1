package com.example.util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.example.entity.Student;

public class HibernateTest {

    public static void main(String[] args) {

        System.out.println("Starting Hibernate test...");

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        session.beginTransaction();

        // INSERT DATA
        Student s1 = new Student(1, "Vinay", "Hyderabad");
        Student s2 = new Student(2, "Ravi", "Bangalore");

        session.persist(s1);
        session.persist(s2);

        session.getTransaction().commit();

        session.close();
        factory.close();

        System.out.println("Student records inserted successfully");
    }
}
