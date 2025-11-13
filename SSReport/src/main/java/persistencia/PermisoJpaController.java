package persistencia;

import logica.Usuarios.Permiso;
import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;
import persistencia.exceptions.NonexistentEntityException;

public class PermisoJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public PermisoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public PermisoJpaController () {
        this.emf = Persistence.createEntityManagerFactory("SSReportPU");
    }

    public void create(Permiso permiso) {
        if (permiso == null) {
            throw new IllegalArgumentException("Permiso entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(permiso); // Persistir Permiso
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

    public void edit(Permiso permiso) throws NonexistentEntityException, Exception {
        if (permiso == null) {
            throw new IllegalArgumentException("Permiso entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            permiso = em.merge(permiso); // Merge actualiza el Permiso
            em.getTransaction().commit();
        } catch (EntityNotFoundException enfe) {
            throw new NonexistentEntityException("The Permiso with id " + permiso.getIdPermiso() + " no longer exists.", enfe);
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
            Permiso permiso;
            try {
                permiso = em.getReference(Permiso.class, id);
                permiso.getIdPermiso(); // Comprobamos si el permiso existe
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The Permiso with id " + id + " no longer exists.", enfe);
            }
            em.remove(permiso); // Eliminamos el Permiso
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

    public List<Permiso> findPermisoEntities() {
        return findPermisoEntities(true, -1, -1);
    }

    public List<Permiso> findPermisoEntities(int maxResults, int firstResult) {
        return findPermisoEntities(false, maxResults, firstResult);
    }

    private List<Permiso> findPermisoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Permiso> cq = cb.createQuery(Permiso.class);
            Root<Permiso> root = cq.from(Permiso.class);
            cq.select(root); // Seleccionar todos los permisos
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

    public Permiso findPermiso(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Permiso.class, id);
        } finally {
            em.close();
        }
    }

    public int getPermisoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Permiso> root = cq.from(Permiso.class);
            cq.select(cb.count(root)); // Contamos todos los permisos
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
}
