package persistencia;

import logica.Produccion.Polveo;
import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;
import persistencia.exceptions.NonexistentEntityException;

public class PolveoJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public PolveoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public PolveoJpaController() {
        this.emf = Persistence.createEntityManagerFactory("SSReportPU");
    }

    public void create(Polveo polveo) {
        if (polveo == null) {
            throw new IllegalArgumentException("Polveo entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(polveo);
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

    public void edit(Polveo polveo) throws NonexistentEntityException, Exception {
        if (polveo == null) {
            throw new IllegalArgumentException("Polveo entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            polveo = em.merge(polveo);
            em.getTransaction().commit();
        } catch (EntityNotFoundException enfe) {
            throw new NonexistentEntityException("The Polveo with id " + polveo.getIdPolveo() + " no longer exists.", enfe);
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void destroy(int idPolveo) throws NonexistentEntityException {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Polveo polveo;
            try {
                polveo = em.getReference(Polveo.class, idPolveo);
                polveo.getIdPolveo();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The Polveo with id " + idPolveo + " no longer exists.", enfe);
            }
            em.remove(polveo);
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

    public List<Polveo> findPolveoEntities() {
        return findPolveoEntities(true, -1, -1);
    }

    public List<Polveo> findPolveoEntities(int maxResults, int firstResult) {
        return findPolveoEntities(false, maxResults, firstResult);
    }

    private List<Polveo> findPolveoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Polveo> cq = cb.createQuery(Polveo.class);
            Root<Polveo> root = cq.from(Polveo.class);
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

    public Polveo findPolveo(int idPolveo) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Polveo.class, idPolveo);
        } finally {
            em.close();
        }
    }

    public int getPolveoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Polveo> root = cq.from(Polveo.class);
            cq.select(cb.count(root));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    public List<Polveo> findPolveoByProduccion(int idProduccion) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Polveo> cq = cb.createQuery(Polveo.class);
            Root<Polveo> root = cq.from(Polveo.class);

            // Filtramos por idProduccion
            cq.select(root).where(cb.equal(root.get("idProduccion").get("idProduccion"), idProduccion));

            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

}
