package persistencia;

import logica.Produccion.Merma;
import logica.Produccion.Produccion;
import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;
import persistencia.exceptions.NonexistentEntityException;

public class MermaJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public MermaJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public MermaJpaController() {
        this.emf = Persistence.createEntityManagerFactory("SSReportPU");
    }

    public void create(Merma merma) {
        if (merma == null) {
            throw new IllegalArgumentException("Merma entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(merma);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void edit(Merma merma) throws NonexistentEntityException, Exception {
        if (merma == null) {
            throw new IllegalArgumentException("Merma entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            merma = em.merge(merma);
            em.getTransaction().commit();
        } catch (EntityNotFoundException enfe) {
            throw new NonexistentEntityException("The Merma with id " + merma.getIdMerma() + " no longer exists.", enfe);
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void destroy(int id) throws NonexistentEntityException {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Merma merma;
            try {
                merma = em.getReference(Merma.class, id);
                merma.getIdMerma();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The Merma with id " + id + " no longer exists.", enfe);
            }
            em.remove(merma);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Merma> findMermaEntities() {
        return findMermaEntities(true, -1, -1);
    }

    public List<Merma> findMermaEntities(int maxResults, int firstResult) {
        return findMermaEntities(false, maxResults, firstResult);
    }

    private List<Merma> findMermaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Merma> cq = cb.createQuery(Merma.class);
            Root<Merma> root = cq.from(Merma.class);
            cq.select(root);
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Merma findMerma(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Merma.class, id);
        } finally {
            em.close();
        }
    }

    public int getMermaCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Merma> root = cq.from(Merma.class);
            cq.select(cb.count(root));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    public List<Merma> findMermaByProduccion(Produccion produccion) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Merma> cq = cb.createQuery(Merma.class);
            Root<Merma> root = cq.from(Merma.class);
            Join<Merma, Produccion> produccionJoin = root.join("idProduccion", JoinType.INNER);
            cq.select(root).where(cb.equal(produccionJoin.get("idProduccion"), produccion));
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }
}

