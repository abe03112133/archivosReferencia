package persistencia;

import logica.Produccion.Lote;
import logica.Produccion.Produccion;
import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;
import persistencia.exceptions.NonexistentEntityException;

public class LoteJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public LoteJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public LoteJpaController() {
        this.emf = Persistence.createEntityManagerFactory("SSReportPU");
    }

    public void create(Lote lote) {
        if (lote == null) {
            throw new IllegalArgumentException("Lote entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(lote); // Persistir Lote, JPA se encarga de la relación con Produccion automáticamente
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

    public void edit(Lote lote) throws NonexistentEntityException, Exception {
        if (lote == null) {
            throw new IllegalArgumentException("Lote entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            lote = em.merge(lote); // Merge actualiza el Lote con los nuevos datos
            em.getTransaction().commit();
        } catch (EntityNotFoundException enfe) {
            throw new NonexistentEntityException("The Lote with id " + lote.getBatchId() + " no longer exists.", enfe);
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
            Lote lote;
            try {
                lote = em.getReference(Lote.class, id);
                lote.getBatchId(); // Comprobamos si el Lote existe
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The Lote with id " + id + " no longer exists.", enfe);
            }
            em.remove(lote); // Eliminamos el Lote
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

    public List<Lote> findLoteEntities() {
        return findLoteEntities(true, -1, -1);
    }

    public List<Lote> findLoteEntities(int maxResults, int firstResult) {
        return findLoteEntities(false, maxResults, firstResult);
    }

    private List<Lote> findLoteEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Lote> cq = cb.createQuery(Lote.class);
            Root<Lote> root = cq.from(Lote.class);
            cq.select(root); // Seleccionar todos los lotes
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

    public Lote findLote(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Lote.class, id);
        } finally {
            em.close();
        }
    }

    public int getLoteCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Lote> root = cq.from(Lote.class);
            cq.select(cb.count(root)); // Contamos todos los lotes
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    public List<Lote> findLoteByProduccion(Produccion produccion) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Lote> cq = cb.createQuery(Lote.class);
            Root<Lote> root = cq.from(Lote.class);

            // Join con Produccion, utilizando la propiedad idProduccion en Lote
            Join<Lote, Produccion> produccionJoin = root.join("idProduccion", JoinType.INNER);

            // Filtramos por la entidad Produccion
            cq.select(root).where(cb.equal(produccionJoin, produccion));

            // Ejecutamos la consulta
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Lote> findLoteBySilo(int silo) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Lote> cq = cb.createQuery(Lote.class);
            Root<Lote> root = cq.from(Lote.class);

            // Filtramos por silo
            Predicate siloPredicate = cb.equal(root.get("silo"), silo);

            cq.select(root).where(siloPredicate); // Aplicamos el filtro por silo
            Query query = em.createQuery(cq);
            return query.getResultList(); // Retornamos los lotes que coinciden con el silo
        } finally {
            em.close();
        }
    }

    public List<Lote> findLoteByBatidora(int batidora) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Lote> cq = cb.createQuery(Lote.class);
            Root<Lote> root = cq.from(Lote.class);

            // Filtramos por batidora
            Predicate batidoraPredicate = cb.equal(root.get("batidora"), batidora);

            cq.select(root).where(batidoraPredicate); // Aplicamos el filtro por batidora
            Query query = em.createQuery(cq);
            return query.getResultList(); // Retornamos los lotes que coinciden con la batidora
        } finally {
            em.close();
        }
    }

}
