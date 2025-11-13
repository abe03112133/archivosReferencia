package persistencia;

import logica.Produccion.DatoLinea;
import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;
import logica.Produccion.*;
import persistencia.exceptions.NonexistentEntityException;

public class DatoLineaJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public DatoLineaJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    
    public DatoLineaJpaController() {
        this.emf = Persistence.createEntityManagerFactory("SSReportPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(DatoLinea datoLinea) {
        if (datoLinea == null) {
            throw new IllegalArgumentException("DatoLinea entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(datoLinea);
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

    public void edit(DatoLinea datoLinea) throws NonexistentEntityException, Exception {
        if (datoLinea == null) {
            throw new IllegalArgumentException("DatoLinea entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            datoLinea = em.merge(datoLinea);
            em.getTransaction().commit();
        } catch (EntityNotFoundException enfe) {
            throw new NonexistentEntityException("The datoLinea with id " + datoLinea.getIdDatoLinea() + " no longer exists.", enfe);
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
            DatoLinea datoLinea;
            try {
                datoLinea = em.getReference(DatoLinea.class, id);
                datoLinea.getIdDatoLinea();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The datoLinea with id " + id + " no longer exists.", enfe);
            }
            em.remove(datoLinea);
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

    public List<DatoLinea> findDatoLineaEntities() {
        return findDatoLineaEntities(true, -1, -1);
    }

    public List<DatoLinea> findDatoLineaEntities(int maxResults, int firstResult) {
        return findDatoLineaEntities(false, maxResults, firstResult);
    }

    private List<DatoLinea> findDatoLineaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<DatoLinea> cq = em.getCriteriaBuilder().createQuery(DatoLinea.class);
            cq.select(cq.from(DatoLinea.class));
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

    public DatoLinea findDatoLinea(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(DatoLinea.class, id);
        } finally {
            em.close();
        }
    }

    public int getDatoLineaCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
            Root<DatoLinea> rt = cq.from(DatoLinea.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    
    public List<DatoLinea> findDatoLineaByProduccion(int idProduccion) {
        EntityManager em = getEntityManager();
        try {
            // Crear la consulta con el Criteria API
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<DatoLinea> cq = cb.createQuery(DatoLinea.class);
            Root<DatoLinea> datoLinea = cq.from(DatoLinea.class);

            // Hacer un JOIN con Produccion (si está relacionado)
            Join<DatoLinea, Produccion> produccionJoin = datoLinea.join("produccion", JoinType.INNER); // Ajustar según el nombre del campo de la relación
            cq.select(datoLinea).where(cb.equal(produccionJoin.get("idProduccion"), idProduccion));

            // Ejecutar la consulta
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<DatoLinea> findDatoLineaByLinea(int idLinea) {
        EntityManager em = getEntityManager();
        try {
            // Crear la consulta con el Criteria API
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<DatoLinea> cq = cb.createQuery(DatoLinea.class);
            Root<DatoLinea> datoLinea = cq.from(DatoLinea.class);

            // Hacer un JOIN con Linea (si está relacionado)
            Join<DatoLinea, Linea> lineaJoin = datoLinea.join("linea", JoinType.INNER); // Ajustar según el nombre del campo de la relación
            cq.select(datoLinea).where(cb.equal(lineaJoin.get("idLinea"), idLinea));

            // Ejecutar la consulta
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<DatoLinea> findDatoLineaByEquipo(int idEquipo) {
        EntityManager em = getEntityManager();
        try {
            // Crear la consulta con el Criteria API
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<DatoLinea> cq = cb.createQuery(DatoLinea.class);
            Root<DatoLinea> datoLinea = cq.from(DatoLinea.class);

            // Hacer un JOIN con Equipo (si está relacionado)
            Join<DatoLinea, Equipo> equipoJoin = datoLinea.join("equipo", JoinType.INNER); // Ajustar según el nombre del campo de la relación
            cq.select(datoLinea).where(cb.equal(equipoJoin.get("idEquipo"), idEquipo));

            // Ejecutar la consulta
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

}
