package persistencia;

import logica.*;
import javax.persistence.*;

import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;

public class CongeladorJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public CongeladorJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // CREATE
    public void create(Congelador congelador) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(congelador);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // EDIT
    public void edit(Congelador congelador) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            congelador = em.merge(congelador);
            em.getTransaction().commit();
        } catch (Exception ex) {
            throw new Exception("Error al editar Congelador con id " + congelador.getId(), ex);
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
            Congelador congelador;
            try {
                congelador = em.getReference(Congelador.class, id);
                congelador.getId(); // fuerza la carga
            } catch (EntityNotFoundException enfe) {
                throw new Exception("El congelador con id " + id + " no existe.", enfe);
            }
            em.remove(congelador);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // FIND ALL
    public List<Congelador> findCongeladorEntities() {
        return findCongeladorEntities(true, -1, -1);
    }

    // FIND ALL con paginación
    public List<Congelador> findCongeladorEntities(int maxResults, int firstResult) {
        return findCongeladorEntities(false, maxResults, firstResult);
    }

    private List<Congelador> findCongeladorEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Congelador> cq = em.getCriteriaBuilder().createQuery(Congelador.class);
            cq.select(cq.from(Congelador.class));
            TypedQuery<Congelador> q = em.createQuery(cq);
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
    public Congelador findCongelador(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Congelador.class, id);
        } finally {
            em.close();
        }
    }

    // COUNT
    public int getCongeladorCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
            Root<Congelador> rt = cq.from(Congelador.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    public Congelador findUltimoCongelador() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Congelador> cq = cb.createQuery(Congelador.class);
            Root<Congelador> root = cq.from(Congelador.class);
            cq.select(root);
            cq.orderBy(cb.desc(root.get("id")));
            TypedQuery<Congelador> query = em.createQuery(cq);
            query.setMaxResults(1);
            List<Congelador> resultado = query.getResultList();
            return resultado.isEmpty() ? null : resultado.get(0);
        } finally {
            em.close();
        }
    }

    public List<Congelador> findUltimosCongeladores() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Congelador> cq = cb.createQuery(Congelador.class);
            Root<Congelador> root = cq.from(Congelador.class);
            cq.select(root);
            cq.orderBy(cb.desc(root.get("id"))); // Orden descendente por ID (más recientes primero)

            TypedQuery<Congelador> query = em.createQuery(cq);
            query.setMaxResults(8); // Últimos 8 registros

            return query.getResultList();
        } finally {
            em.close();
        }
    }

}
