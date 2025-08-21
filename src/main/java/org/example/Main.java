package org.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class Main {
    public static void main(String[] args) {
        //HibernateUtil hibernateUtil = new HibernateUtil();
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Domicilio domicilio = new Domicilio("Ciudad de Mendoza", "Fader", 709);
        session.persist(domicilio);

        tx.commit();
        session.close();
    }
}