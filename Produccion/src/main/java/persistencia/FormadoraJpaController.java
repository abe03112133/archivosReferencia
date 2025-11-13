package persistencia;

import logica.*;
import javax.persistence.*;

import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;

public class FormadoraJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public FormadoraJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // CREATE
    public void create(Formadora formadora) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(formadora);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // EDIT
    public void edit(Formadora formadora) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            formadora = em.merge(formadora);
            em.getTransaction().commit();
        } catch (Exception ex) {
            throw new Exception("Error al editar Formadora con id " + formadora.getId(), ex);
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
            Formadora formadora;
            try {
                formadora = em.getReference(Formadora.class, id);
                formadora.getId();
            } catch (EntityNotFoundException enfe) {
                throw new Exception("El registro con id " + id + " no existe.", enfe);
            }
            em.remove(formadora);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // FIND ALL
    public List<Formadora> findFormadoraEntities() {
        return findFormadoraEntities(true, -1, -1);
    }

    public List<Formadora> findFormadoraEntities(int maxResults, int firstResult) {
        return findFormadoraEntities(false, maxResults, firstResult);
    }

    private List<Formadora> findFormadoraEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Formadora> cq = em.getCriteriaBuilder().createQuery(Formadora.class);
            cq.select(cq.from(Formadora.class));
            TypedQuery<Formadora> q = em.createQuery(cq);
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
    public Formadora findFormadora(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Formadora.class, id);
        } finally {
            em.close();
        }
    }

    // COUNT
    public int getFormadoraCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
            Root<Formadora> rt = cq.from(Formadora.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    public Formadora findUltimaFormadora() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Formadora> cq = cb.createQuery(Formadora.class);
            Root<Formadora> root = cq.from(Formadora.class);
            cq.select(root);
            cq.orderBy(cb.desc(root.get("id")));
            TypedQuery<Formadora> query = em.createQuery(cq);
            query.setMaxResults(1);
            List<Formadora> resultado = query.getResultList();
            return resultado.isEmpty() ? null : resultado.get(0);
        } finally {
            em.close();
        }
    }

    public List<Formadora> findUltimasFormadoras() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Formadora> cq = cb.createQuery(Formadora.class);
            Root<Formadora> root = cq.from(Formadora.class);
            cq.select(root);
            cq.orderBy(cb.desc(root.get("id")));

            TypedQuery<Formadora> query = em.createQuery(cq);
            query.setMaxResults(8);

            return query.getResultList();
        } finally {
            em.close();
        }
    }

}
