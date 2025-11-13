package persistencia;

import logica.*;
import javax.persistence.*;

import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;

public class DivisoraJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public DivisoraJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // CREATE
    public void create(Divisora divisora) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(divisora);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // EDIT
    public void edit(Divisora divisora) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            divisora = em.merge(divisora);
            em.getTransaction().commit();
        } catch (Exception ex) {
            throw new Exception("Error al editar Divisora con id " + divisora.getId(), ex);
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // DESTROY
    public void destroy(int id) throws Exception {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Divisora divisora;
            try {
                divisora = em.getReference(Divisora.class, id);
                divisora.getId();
            } catch (EntityNotFoundException enfe) {
                throw new Exception("El registro con id " + id + " no existe.", enfe);
            }
            em.remove(divisora);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // FIND ALL
    public List<Divisora> findDivisoraEntities() {
        return findDivisoraEntities(true, -1, -1);
    }

    public List<Divisora> findDivisoraEntities(int maxResults, int firstResult) {
        return findDivisoraEntities(false, maxResults, firstResult);
    }

    private List<Divisora> findDivisoraEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Divisora> cq = em.getCriteriaBuilder().createQuery(Divisora.class);
            cq.select(cq.from(Divisora.class));
            TypedQuery<Divisora> q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    // FIND BY ID
    public Divisora findDivisora(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Divisora.class, id);
        } finally {
            em.close();
        }
    }

    // COUNT
    public int getDivisoraCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
            Root<Divisora> rt = cq.from(Divisora.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    public Divisora findUltimaDivisora() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Divisora> cq = cb.createQuery(Divisora.class);
            Root<Divisora> root = cq.from(Divisora.class);
            cq.select(root);
            cq.orderBy(cb.desc(root.get("id")));
            TypedQuery<Divisora> query = em.createQuery(cq);
            query.setMaxResults(1);
            List<Divisora> resultado = query.getResultList();
            return resultado.isEmpty() ? null : resultado.get(0);
        } finally {
            em.close();
        }
    }

    public List<Divisora> findUltimasDivisoras() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Divisora> cq = cb.createQuery(Divisora.class);
            Root<Divisora> root = cq.from(Divisora.class);
            cq.select(root);
            cq.orderBy(cb.desc(root.get("id")));

            TypedQuery<Divisora> query = em.createQuery(cq);
            query.setMaxResults(8);

            return query.getResultList();
        } finally {
            em.close();
        }
    }

}
