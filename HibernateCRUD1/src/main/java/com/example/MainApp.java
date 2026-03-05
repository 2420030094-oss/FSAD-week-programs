package com.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.entity.Product;
import com.example.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        // Creating products
        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Phone", "Android Phone", 20000, 20);
        session.save(new Product("Mouse", "Wireless Mouse", 500, 25));
        session.save(new Product("Keyboard", "Mechanical Keyboard", 2000, 10));
        session.save(new Product("Monitor", "LED Monitor", 12000, 5));
        session.save(new Product("Tablet", "Android Tablet", 15000, 8));
        session.save(new Product("Speaker", "Bluetooth Speaker", 2500, 12));
        session.save(new Product("Printer", "Laser Printer", 8000, 4));
        session.save(new Product("Webcam", "HD Webcam", 3000, 6));
        session.save(p1);
        session.save(p2);

        tx.commit();
        session.close();

        System.out.println("Products inserted successfully!");
    }
}
