package leiapp.entity.card;

import leiapp.data.ExceptionHandler;
import leiapp.data.GenericService;
import leiapp.entity.atom.Atom;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * A card service for data access.
 */
public class CardService extends GenericService<Card> {
    /**
     * Creates a card service.
     */
    public CardService() {
        super(Card.class);
    }

    /**
     * Returns the atoms of a card.
     *
     * @param card a card
     * @return A list of atoms.
     */
    public List<Atom> getAtomsOfCard(Card card) {
        EntityManager entityManager = getEntityManager();
        EntityTransaction transaction = null;

        try {
            transaction = entityManager.getTransaction();
            transaction.begin();
            String queryString = "SELECT c FROM Card c LEFT JOIN FETCH c.atoms a WHERE c.id = :id";
            TypedQuery<Card> query = getEntityManager().createQuery(queryString, Card.class);
            Card fetchedCard = query.setParameter("id", card.getId()).getSingleResult();
            List<Atom> atoms = fetchedCard.getAtoms();

            transaction.commit();

            return atoms;
        } catch (RuntimeException e) {
            ExceptionHandler.logException(e);

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            ExceptionHandler.handleException(e);
            throw e;
        } finally {
            entityManager.close();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isRemoved(EntityManager entityManager, Card card) {
        return card.getId() != null && entityManager.find(Card.class, card.getId()) == null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Boolean isTransient(Card card) {
        return card.getId() == null;
    }
}
