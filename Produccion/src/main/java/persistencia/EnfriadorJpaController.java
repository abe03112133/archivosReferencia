package persistencia;

import logica.*;
import javax.persistence.*;

import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;

public class EnfriadorJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public EnfriadorJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // CREATE
    public void create(Enfriador enfriador) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(enfriador);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // EDIT
    public void edit(Enfriador enfriador) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            enfriador = em.merge(enfriador);
            em.getTransaction().commit();
        } catch (Exception ex) {
            throw new Exception("Error al editar Enfriador con id " + enfriador.getId(), ex);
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
            Enfriador enfriador;
            try {
                enfriador = em.getReference(Enfriador.class, id);
                enfriador.getId();
            } catch (EntityNotFoundException enfe) {
                throw new Exception("El enfriador con id " + id + " no existe.", enfe);
            }
            em.remove(enfriador);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // FIND ALL
    public List<Enfriador> findEnfriadorEntities() {
        return findEnfriadorEntities(true, -1, -1);
    }

    public List<Enfriador> findEnfriadorEntities(int maxResults, int firstResult) {
        return findEnfriadorEntities(false, maxResults, firstResult);
    }

    private List<Enfriador> findEnfriadorEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Enfriador> cq = em.getCriteriaBuilder().createQuery(Enfriador.class);
            cq.select(cq.from(Enfriador.class));
            TypedQuery<Enfriador> q = em.createQuery(cq);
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
    public Enfriador findEnfriador(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Enfriador.class, id);
        } finally {
            em.close();
        }
    }

    // COUNT
    public int getEnfriadorCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
            Root<Enfriador> rt = cq.from(Enfriador.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    public Enfriador findUltimoEnfriador() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Enfriador> cq = cb.createQuery(Enfriador.class);
            Root<Enfriador> root = cq.from(Enfriador.class);
            cq.select(root);
            cq.orderBy(cb.desc(root.get("id")));
            TypedQuery<Enfriador> query = em.createQuery(cq);
            query.setMaxResults(1);
            List<Enfriador> resultado = query.getResultList();
            return resultado.isEmpty() ? null : resultado.get(0);
        } finally {
            em.close();
        }
    }

    public List<Enfriador> findUltimosEnfriadores() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Enfriador> cq = cb.createQuery(Enfriador.class);
            Root<Enfriador> root = cq.from(Enfriador.class);
            cq.select(root);
            cq.orderBy(cb.desc(root.get("id")));

            TypedQuery<Enfriador> query = em.createQuery(cq);
            query.setMaxResults(8);

            return query.getResultList();
        } finally {
            em.close();
        }
    }

}
