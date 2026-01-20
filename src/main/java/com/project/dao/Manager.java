package com.project.dao;

import com.project.domain.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.service.ServiceRegistry;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.Collection;
import java.util.List;

/**
 * Manager - Gestiona les operacions amb la base de dades
 */
public class Manager {

    private static SessionFactory factory;

    /**
     * Crea la SessionFactory (una sola vegada per aplicació)
     */
    public static void createSessionFactory() {
        try {
            Configuration configuration = new Configuration();
            Properties properties = new Properties();
            
            // Carreguem hibernate.properties
            try (InputStream input = Manager.class.getClassLoader()
                    .getResourceAsStream("hibernate.properties")) {
                if (input == null) {
                    throw new IOException("No s'ha trobat hibernate.properties");
                }
                properties.load(input);
                configuration.addProperties(properties);
            }
            
            // Registrem les entitats
            configuration.addAnnotatedClass(Faccio.class);
            configuration.addAnnotatedClass(Personatge.class);
            configuration.addAnnotatedClass(Habilitat.class);

            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                    .applySettings(configuration.getProperties()).build();
            factory = configuration.buildSessionFactory(serviceRegistry);
            
            System.out.println("[OK] SessionFactory creada correctament");
        } catch (Throwable ex) {
            System.err.println("Error inicialitzant Hibernate: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    /**
     * Tanca la SessionFactory
     */
    public static void close() {
        if (factory != null) {
            factory.close();
            System.out.println("[OK] SessionFactory tancada");
        }
    }

    // =================================================================
    // OPERACIONS AMB FACCIONS
    // =================================================================

    /**
     * Crea una nova facció
     */
    public static Faccio addFaccio(String nom, String resum) {
        Session session = null;
        Transaction tx = null;
        Faccio faccio = null;
        
        try {
            session = factory.openSession();
            tx = session.beginTransaction();
            
            faccio = new Faccio(nom, resum);
            session.persist(faccio);
            
            tx.commit();
            System.out.println("[OK] Facció creada: " + nom);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Error creant facció: " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }
        
        return faccio;
    }

    // =================================================================
    // OPERACIONS AMB HABILITATS
    // =================================================================

    /**
     * Crea una nova habilitat
     */
    public static Habilitat addHabilitat(String nom, String descripcio, Integer cost) {
        Session session = null;
        Transaction tx = null;
        Habilitat habilitat = null;
        // -----
        // TO DO
        // -----
        try {
            session = factory.openSession();
            tx = session.beginTransaction();
            
            habilitat = new Habilitat(nom, descripcio, cost);
            session.persist(habilitat);
            
            tx.commit();
            System.out.println("[OK] habilitat creada: " + nom+" (cost: "+cost+")");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Error creant habilitat: " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }

        return habilitat;

    }

    // =================================================================
    // OPERACIONS AMB PERSONATGES
    // =================================================================

    /*
    Exemples d'ús en el main (Es poden passar 0 o vàries habilitats)

    // Amb 0 habilitats
    Manager.addPersonatge("Warden", 2.5, 3.0, cavallers);

    // Amb 1 habilitat
    Manager.addPersonatge("Warden", 2.5, 3.0, cavallers, guardBreak);

    // Amb 2 habilitats
    Manager.addPersonatge("Warden", 2.5, 3.0, cavallers, guardBreak, shoulderBash);

    // Amb 3 o més habilitats
    Manager.addPersonatge("Warden", 2.5, 3.0, cavallers, guardBreak, shoulderBash, parry);    
    */

    /**
     * Crea un nou personatge amb facció i habilitats
     */
    public static Personatge addPersonatge(String nom, Double atac, Double defensa, 
                                          Faccio faccio, Habilitat... habilitats) {
        Session session = null;
        Transaction tx = null;
        Personatge personatge = null;
        // -----
        // TO DO
        // -----
        /*try {
            session = factory.openSession();
            tx = session.beginTransaction();
            Faccio facciodb = new Faccio(faccio);
            Habilitat[] habilitatsdb = new Habilitat[habilitats.length];
            for (int i = 0; i < habilitats.length; i++) {
                habilitatsdb[i] = new Habilitat(habilitats[i]);
            }
            personatge = new Personatge(nom, atac,defensa, faccio, habilitats);
            session.persist(personatge);
            session.MERGE(facciodb);
            for(Habilitat habilitat: habilitats){
                session.MERGE(habilitat);
            }

            
            tx.commit();
            System.out.println("[OK] Personatge creat: " + nom +" ( "+faccio+")");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Error creant personatge: " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }
        */
        return personatge;
    }


    // =================================================================
    // OPERACIONS PER IMPRIMIR PER PANTALLA
    // =================================================================

    /**
     * Mostra totes les habilitats
     */
    public static void printHabilitats() {
        Session session = null;
        
        try {
            session = factory.openSession();
            List<Habilitat> habilitats = session.createQuery("FROM Habilitat", Habilitat.class).list();
            
            System.out.println("\nHABILITATS:");
            for (Habilitat h : habilitats) {
                System.out.println("  - " + h.getNom() + ": " + h.getDescripcio() + 
                                 " (Cost: " + h.getCostEstamina() + ")");
            }
        } catch (Exception e) {
            System.err.println("Error llegint habilitats: " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }
    }

    /**
     * Mostra totes les faccions
     */
    public static void printFaccions() {
        Session session = null;
        
        try {
            session = factory.openSession();
            List<Faccio> faccions = session.createQuery("FROM Faccio", Faccio.class).list();
            
            System.out.println("\nFACCIONS:");
            for (Faccio f : faccions) {
                System.out.println("  - " + f.getNom() + ": " + f.getResum());
            }
        } catch (Exception e) {
            System.err.println("Error llegint faccions: " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }
    }

    /**
     * Mostra tots els personatges
     */
    public static void printPersonatges() {
        // -----
        // TO DO
        // -----
       /*Session session = null;
        try {
            session = factory.openSession();
            List<Personatge> personatges = session.createQuery("FROM Personatge", Personatge.class).list();
            
            System.out.println("\nPERSONATGES:");
            for (Personatge p : personatges) {
                System.out.println(p.getNom()+" ("+p.getFaccio().getNom()+")");
                System.out.println("Atac: "+p.getAtac()+" | "+"Defensa: "+p.getDefensa());
                StringBuilder habilitatsStr = new StringBuilder();
                for (Habilitat h : p.getHabilitats()) {
                    habilitatsStr.append(h.getNom()).append(", ");
                }
                if (habilitatsStr.length() > 0) {
                    habilitatsStr.setLength(habilitatsStr.length() - 2); 
                }
                System.out.println("Habilitat: "+habilitatsStr.toString() + ")");
            }
        } catch (Exception e) {
            System.err.println("Error llegint personatges: " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }         */

    }
}