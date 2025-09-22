package org.alp2.hibernate;

import org.alp2.hibernate.demo.entity.Instructor;
import org.alp2.hibernate.demo.entity.Student;
import org.alp2.hibernate.demo.entity.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class CreateUserStudentInstructorDemo {

    public static void main(String[] args) {
        // create session factory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Student.class)
                .addAnnotatedClass(Instructor.class)
                .buildSessionFactory();
        // create session
        Session session = factory.getCurrentSession();
        try {
            // create the object
            Student tempStudent = new Student("Alp2","Baba","alp2@gmail.com","Football");
            Instructor tempInstructor = new Instructor("Kenan","P","kenan@gmail.com",20000.00);

            // create the address object


            // start a transaction
            session.beginTransaction();
            // save the object
            System.out.println("Saving the student and instructors...");

            session.save(tempStudent);
            session.save(tempInstructor);
            // commit the transaction
            session.getTransaction().commit();
            System.out.println("Done!!");
        } finally {
            // clean up code
            session.close();
            factory.close();
        }
    }
}
