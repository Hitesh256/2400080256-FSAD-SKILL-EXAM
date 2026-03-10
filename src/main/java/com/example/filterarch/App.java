package com.example.filterarch;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.filterarch1.Employee;   // ✅ IMPORTANT IMPORT

public class App {
    public static void main(String[] args) {

        // Create SessionFactory
        SessionFactory sf = new Configuration()
                .configure()
                .buildSessionFactory();

        // Open Session
        Session s = sf.openSession();

        // Begin Transaction
        Transaction tx = s.beginTransaction();

        // Create Employee objects
        Employee e1 = new Employee(101, "cvb", 34, 65789.00);
        Employee e2 = new Employee(102, "ert", 36, 66734.00);
        Employee e3 = new Employee(103, "sdf", 38, 70000.00);
        Employee e4 = new Employee(104, "ghj", 31, 75789.00);

        // Save records
        s.save(e1);
        s.save(e2);
        s.save(e3);
        s.save(e4);

        // Count employees
        Long count = s.createQuery(
                "select count(e.empid) from Employee e",
                Long.class
        ).getSingleResult();

        System.out.println("No of records in Employee table: " + count);

        // Sum of salaries
        Double sumSalary = s.createQuery(
                "select sum(e.salary) from Employee e",
                Double.class
        ).getSingleResult();

        System.out.println("Total salary paid to employees: " + sumSalary);

        // Commit and close
        tx.commit();
        s.close();
        sf.close();
    }
}
