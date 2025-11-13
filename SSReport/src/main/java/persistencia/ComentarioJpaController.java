package persistencia;

import logica.Produccion.*;
import persistencia.exceptions.NonexistentEntityException;
import javax.persistence.*;
import javax.persistence.criteria.*;
import java.io.Serializable;
import java.util.List;

public class ComentarioJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public ComentarioJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public ComentarioJpaController() {
        this.emf = Persistence.createEntityManagerFactory("SSReportPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Comentario comentario) {
        if (comentario == null) {
            throw new IllegalArgumentException("Comentario entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(comentario);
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

    public void edit(Comentario comentario) throws NonexistentEntityException, Exception {
        if (comentario == null) {
            throw new IllegalArgumentException("Comentario entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            comentario = em.merge(comentario);
            em.getTransaction().commit();
        } catch (EntityNotFoundException enfe) {
            throw new NonexistentEntityException("The Comentario with id " + comentario.getIdComentario() + " no longer exists.", enfe);
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void destroy(int idComentario) throws NonexistentEntityException {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Comentario comentario;
            try {
                comentario = em.getReference(Comentario.class, idComentario);
                comentario.getIdComentario();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The Comentario with id " + idComentario + " no longer exists.", enfe);
            }
            em.remove(comentario);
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

    public List<Comentario> findComentarioEntities() {
        return findComentarioEntities(true, -1, -1);
    }

    public List<Comentario> findComentarioEntities(int maxResults, int firstResult) {
        return findComentarioEntities(false, maxResults, firstResult);
    }

    private List<Comentario> findComentarioEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Comentario> cq = cb.createQuery(Comentario.class);
            Root<Comentario> root = cq.from(Comentario.class);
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

    public Comentario findComentario(int idComentario) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Comentario.class, idComentario);
        } finally {
            em.close();
        }
    }

    public int getComentarioCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Comentario> root = cq.from(Comentario.class);
            cq.select(cb.count(root));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    public List<Comentario> findComentarioByProduccion(int idProduccion) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Comentario> cq = cb.createQuery(Comentario.class);
            Root<Comentario> root = cq.from(Comentario.class);

            // Suponiendo que Comentario tiene una relación con Produccion llamada "idProduccion"
            cq.select(root).where(cb.equal(root.get("idProduccion").get("idProduccion"), idProduccion));

            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Comentario> findComentarioByUsuario(int idEmpleado) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Comentario> cq = cb.createQuery(Comentario.class);
            Root<Comentario> root = cq.from(Comentario.class);

            // Filtramos por idEmpleado
            cq.select(root).where(cb.equal(root.get("idEmpleado").get("idUsuario"), idEmpleado));

            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

}
