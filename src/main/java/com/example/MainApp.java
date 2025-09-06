package com.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student student = new Student("Alice", "alice@example.com");
        session.save(student);

        tx.commit();
        session.close();
        System.out.println("Student saved successfully!");
    }
}
