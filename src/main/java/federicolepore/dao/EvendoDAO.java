package federicolepore.dao;

import federicolepore.entities.Evento;
import federicolepore.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class EvendoDAO {

    private final EntityManager entityManager;

    public EvendoDAO(EntityManager entityManager) {
        this.entityManager = entityManager;
    }


    public void saveEvento(Evento newEvento) {
        // 1 - creare la transazione
        EntityTransaction transaction = this.entityManager.getTransaction();
        // 2 - parte la transazione
        transaction.begin();
        // 3 - aggiungiamo l'oggetto al PersistenceContext -> diventa managed
        entityManager.persist(newEvento);
        // 4 - commit dell'oggetto -> diventa una nuova riga della nostra tabella
        transaction.commit();

        System.out.println("L' evento " + newEvento.getTitolo() + " è stato aggiunto");

    }

    public Evento getById(long eventId) {
        Evento e = entityManager.find(Evento.class, eventId);
        if (e == null) throw new NotFoundException(eventId);
        return e;
    }

    
}
