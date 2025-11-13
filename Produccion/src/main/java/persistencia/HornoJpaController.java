package persistencia;

import logica.*;
import javax.persistence.*;

import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;

public class HornoJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public HornoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // CREATE
    public void create(Horno horno) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(horno);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // EDIT
    public void edit(Horno horno) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            horno = em.merge(horno);
            em.getTransaction().commit();
        } catch (Exception ex) {
            throw new Exception("Error al editar Horno con id " + horno.getId(), ex);
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // DESTROY
    public void destroy(int id) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Horno horno;
            try {
                horno = em.getReference(Horno.class, id);
                horno.getId();
            } catch (EntityNotFoundException enfe) {
                throw new Exception("El horno con id " + id + " no existe.", enfe);
            }
            em.remove(horno);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // FIND ALL
    public List<Horno> findHornoEntities() {
        return findHornoEntities(true, -1, -1);
    }

    public List<Horno> findHornoEntities(int maxResults, int firstResult) {
        return findHornoEntities(false, maxResults, firstResult);
    }

    private List<Horno> findHornoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Horno> cq = em.getCriteriaBuilder().createQuery(Horno.class);
            cq.select(cq.from(Horno.class));
            TypedQuery<Horno> q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    // FIND by ID
    public Horno findHorno(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Horno.class, id);
        } finally {
            em.close();
        }
    }

    // COUNT
    public int getHornoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
            Root<Horno> rt = cq.from(Horno.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    public Horno findUltimoHorno() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Horno> cq = cb.createQuery(Horno.class);
            Root<Horno> root = cq.from(Horno.class);
            cq.select(root);
            cq.orderBy(cb.desc(root.get("id")));  // Ordenar por id descendente
            TypedQuery<Horno> query = em.createQuery(cq);
            query.setMaxResults(1);  // Solo 1 resultado
            List<Horno> resultado = query.getResultList();
            return resultado.isEmpty() ? null : resultado.get(0);
        } finally {
            em.close();
        }
    }

    public List<Horno> findUltimosHornos() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Horno> cq = cb.createQuery(Horno.class);
            Root<Horno> root = cq.from(Horno.class);
            cq.select(root);
            cq.orderBy(cb.desc(root.get("id")));

            TypedQuery<Horno> query = em.createQuery(cq);
            query.setMaxResults(8);

            return query.getResultList();
        } finally {
            em.close();
        }
    }

}
