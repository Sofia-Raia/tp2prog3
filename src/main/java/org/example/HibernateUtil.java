package org.example;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateUtil {

    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            // Crear ServiceRegistry
            StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                    .configure() // hibernate.cfg.xml
                    .build();

            // Crear Metadata
            Metadata metadata = new MetadataSources(registry)
                    .addAnnotatedClass(Domicilio.class)//agrego todas las clases del proyecto
                    .addAnnotatedClass(Persona.class)
                    .buildMetadata();


            // Construir SessionFactory
            return metadata.getSessionFactoryBuilder().build();

        } catch (Throwable ex) {
            System.err.println("Error al crear SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}

