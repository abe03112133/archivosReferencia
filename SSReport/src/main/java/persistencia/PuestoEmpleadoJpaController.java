package persistencia;

import logica.Usuarios.PuestoEmpleado;
import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;
import persistencia.exceptions.NonexistentEntityException;

public class PuestoEmpleadoJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public PuestoEmpleadoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public PuestoEmpleadoJpaController() {
        this.emf = Persistence.createEntityManagerFactory("SSReportPU");
    }

    public void create(PuestoEmpleado puestoEmpleado) {
        if (puestoEmpleado == null) {
            throw new IllegalArgumentException("PuestoEmpleado entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(puestoEmpleado); // Persistir PuestoEmpleado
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

    public void edit(PuestoEmpleado puestoEmpleado) throws NonexistentEntityException, Exception {
        if (puestoEmpleado == null) {
            throw new IllegalArgumentException("PuestoEmpleado entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            puestoEmpleado = em.merge(puestoEmpleado); // Merge actualiza el PuestoEmpleado
            em.getTransaction().commit();
        } catch (EntityNotFoundException enfe) {
            throw new NonexistentEntityException("The PuestoEmpleado with id " + puestoEmpleado.getIdPuesto() + " no longer exists.", enfe);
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
            PuestoEmpleado puestoEmpleado;
            try {
                puestoEmpleado = em.getReference(PuestoEmpleado.class, id);
                puestoEmpleado.getIdPuesto(); // Comprobamos si el PuestoEmpleado existe
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The PuestoEmpleado with id " + id + " no longer exists.", enfe);
            }
            em.remove(puestoEmpleado); // Eliminamos el PuestoEmpleado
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

    public List<PuestoEmpleado> findPuestoEmpleadoEntities() {
        return findPuestoEmpleadoEntities(true, -1, -1);
    }

    public List<PuestoEmpleado> findPuestoEmpleadoEntities(int maxResults, int firstResult) {
        return findPuestoEmpleadoEntities(false, maxResults, firstResult);
    }

    private List<PuestoEmpleado> findPuestoEmpleadoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<PuestoEmpleado> cq = cb.createQuery(PuestoEmpleado.class);
            Root<PuestoEmpleado> root = cq.from(PuestoEmpleado.class);
            cq.select(root); // Seleccionar todos los puestos de empleados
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

    public PuestoEmpleado findPuestoEmpleado(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(PuestoEmpleado.class, id);
        } finally {
            em.close();
        }
    }

    public int getPuestoEmpleadoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<PuestoEmpleado> root = cq.from(PuestoEmpleado.class);
            cq.select(cb.count(root)); // Contamos todos los puestos de empleados
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

}
