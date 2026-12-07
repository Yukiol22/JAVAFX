package Task_7_3.dao;

import Task_7_3.datasource.MariaDbJpaConnection;
import Task_7_3.entity.Currency;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CurrencyDao {

    public List<Currency> getAllCurrency() {
        EntityManager em = MariaDbJpaConnection.getInstance();
        return em.createQuery("select c from Currency c", Currency.class)
                .getResultList();
    }


    public double getRate(String abbreviation) {
        EntityManager em = MariaDbJpaConnection.getInstance();
        return em.createQuery("select c.rate from Currency c where c.abbreviation = :abbr", Double.class)
                .setParameter("abbr", abbreviation)
                .getSingleResult();

    }


    public void persist(Currency currency) {
        EntityManager em = MariaDbJpaConnection.getInstance();
        em.getTransaction().begin();
        em.persist(currency);
        em.getTransaction().commit();
    }
}