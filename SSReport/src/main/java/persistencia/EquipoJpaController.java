package persistencia;

import logica.Produccion.Equipo;
import logica.Produccion.DatoLinea;
import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;
import persistencia.exceptions.NonexistentEntityException;

public class EquipoJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public EquipoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public EquipoJpaController() {
        this.emf = Persistence.createEntityManagerFactory("SSReportPU");
    }

    public void create(Equipo equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("Equipo entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(equipo);  // Persistir el equipo y, debido a la cascada, los DatoLinea se persistirán automáticamente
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

    public void edit(Equipo equipo) throws NonexistentEntityException, Exception {
        if (equipo == null) {
            throw new IllegalArgumentException("Equipo entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            equipo = em.merge(equipo);
            em.getTransaction().commit();
        } catch (EntityNotFoundException enfe) {
            throw new NonexistentEntityException("The equipo with id " + equipo.getIdEquipo() + " no longer exists.", enfe);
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
            Equipo equipo;
            try {
                equipo = em.getReference(Equipo.class, id);
                equipo.getIdEquipo();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The equipo with id " + id + " no longer exists.", enfe);
            }
            for (DatoLinea datoLinea : equipo.getDatosLinea()) {
                datoLinea.setEquipo(null); // Romper la relación bidireccional
                em.merge(datoLinea);
            }
            em.remove(equipo);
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

    public List<Equipo> findEquipoEntities() {
        return findEquipoEntities(true, -1, -1);
    }

    public List<Equipo> findEquipoEntities(int maxResults, int firstResult) {
        return findEquipoEntities(false, maxResults, firstResult);
    }

    private List<Equipo> findEquipoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Equipo> cq = em.getCriteriaBuilder().createQuery(Equipo.class);
            cq.select(cq.from(Equipo.class));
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

    public Equipo findEquipo(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Equipo.class, id);
        } finally {
            em.close();
        }
    }

    public int getEquipoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
            Root<Equipo> rt = cq.from(Equipo.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
}
