
package persistencia;

import logica.*;
import javax.persistence.*;

import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;

public class EdificioJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public EdificioJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // Crear
    public void create(Edificio edificio) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(edificio);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // Editar
    public void edit(Edificio edificio) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            edificio = em.merge(edificio);
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findEdificio(edificio.getId()) == null) {
                throw new EntityNotFoundException("El edificio con id " + edificio.getId() + " no existe.");
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // Eliminar
    public void destroy(int id) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Edificio edificio;
            try {
                edificio = em.getReference(Edificio.class, id);
                edificio.getId(); // fuerza la carga
            } catch (EntityNotFoundException enfe) {
                throw new EntityNotFoundException("El edificio con id " + id + " no existe.");
            }
            em.remove(edificio);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // Buscar por ID
    public Edificio findEdificio(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Edificio.class, id);
        } finally {
            em.close();
        }
    }

    // Listar todos
    public List<Edificio> findEdificioEntities() {
        return findEdificioEntities(true, -1, -1);
    }

    // Listar con paginación
    public List<Edificio> findEdificioEntities(int maxResults, int firstResult) {
        return findEdificioEntities(false, maxResults, firstResult);
    }

    private List<Edificio> findEdificioEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            Query q = em.createQuery("SELECT e FROM Edificio e");
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    // Contar
    public int getEdificioCount() {
        EntityManager em = getEntityManager();
        try {
            Query q = em.createQuery("SELECT COUNT(e) FROM Edificio e");
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
}
