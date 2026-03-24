package federicolepore;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Application {

    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("u4w16d2-gestioneeventi");

    public static void main(String[] args) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
    }
}
