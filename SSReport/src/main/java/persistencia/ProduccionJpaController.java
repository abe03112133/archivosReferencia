package persistencia;

import logica.Produccion.Produccion;
import logica.Produccion.Producto;
import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.criteria.*;
import persistencia.exceptions.NonexistentEntityException;

public class ProduccionJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public ProduccionJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public ProduccionJpaController() {
        this.emf = Persistence.createEntityManagerFactory("SSReportPU");
    }

    public void create(Produccion produccion) {
        if (produccion == null) {
            throw new IllegalArgumentException("Produccion entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(produccion); // Persistir Producción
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

    public void edit(Produccion produccion) throws NonexistentEntityException, Exception {
        if (produccion == null) {
            throw new IllegalArgumentException("Produccion entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            produccion = em.merge(produccion); // Merge actualiza la Producción
            em.getTransaction().commit();
        } catch (EntityNotFoundException enfe) {
            throw new NonexistentEntityException("The Produccion with id " + produccion.getIdProduccion() + " no longer exists.", enfe);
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
            Produccion produccion;
            try {
                produccion = em.getReference(Produccion.class, id);
                produccion.getIdProduccion(); // Comprobamos si la producción existe
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The Produccion with id " + id + " no longer exists.", enfe);
            }
            em.remove(produccion); // Eliminamos la Producción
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

    public List<Produccion> findProduccionEntities() {
        return findProduccionEntities(true, -1, -1);
    }

    public List<Produccion> findProduccionEntities(int maxResults, int firstResult) {
        return findProduccionEntities(false, maxResults, firstResult);
    }

    public List<Produccion> findProduccionEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Produccion> cq = cb.createQuery(Produccion.class);
            Root<Produccion> root = cq.from(Produccion.class);
            cq.select(root); // Seleccionamos todas las producciones

            // Ordenar los resultados en orden descendente por 'idProduccion' (puedes cambiar el campo)
            cq.orderBy(cb.desc(root.get("idProduccion"))); // Cambiar 'idProduccion' por el campo que prefieras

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

    public Produccion findProduccion(int id) {
        EntityManager em = getEntityManager();
        try {
            Produccion produccion = em.find(Produccion.class, id);
            if (produccion != null) {
                // Forzar la carga de la lista de lotes si es LAZY
                produccion.getLotes().size();
            }
            return produccion;
        } finally {
            em.close();
        }
    }

    public int getProduccionCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Produccion> root = cq.from(Produccion.class);
            cq.select(cb.count(root)); // Contamos todas las producciones
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    // Método para obtener producciones de un producto específico usando CriteriaQuery
    public List<Produccion> findProduccionByProducto(Producto producto) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Produccion> cq = cb.createQuery(Produccion.class);
            Root<Produccion> root = cq.from(Produccion.class);
            Join<Produccion, Producto> productoJoin = root.join("idProducto", JoinType.INNER); // Join con Producto
            cq.select(root).where(cb.equal(productoJoin.get("idProducto"), producto)); // Filtramos por Producto
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    // Método para obtener producciones por estado (finalizada o activa) usando CriteriaQuery
    public List<Produccion> findProduccionByEstado(boolean estado) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Produccion> cq = cb.createQuery(Produccion.class);
            Root<Produccion> root = cq.from(Produccion.class);
            cq.select(root).where(cb.equal(root.get("estado"), estado)); // Filtramos por estado
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    // Método para encontrar producciones por fecha
    public List<Produccion> findProduccionByFecha(Date fecha) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Produccion> cq = cb.createQuery(Produccion.class);
            Root<Produccion> root = cq.from(Produccion.class);

            // Comparar la fecha con el campo 'fecha' de la entidad Produccion
            Predicate fechaPredicate = cb.equal(root.get("fecha"), fecha);

            cq.select(root).where(fechaPredicate); // Aplicamos el filtro por fecha
            Query query = em.createQuery(cq);
            return query.getResultList(); // Retornamos las producciones que coinciden con la fecha
        } finally {
            em.close();
        }
    }

    public Produccion findUltimaProduccionActiva() {
        EntityManager em = getEntityManager();
        try {
            // Crear CriteriaBuilder y CriteriaQuery
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Produccion> cq = cb.createQuery(Produccion.class);
            Root<Produccion> root = cq.from(Produccion.class);

            // Filtramos por estado activo (suponiendo que el campo 'estado' es booleano)
            Predicate estadoPredicate = cb.equal(root.get("estado"), true); // true para activa

            // Realizamos el JOIN FETCH para traer los lotes de la producción
            root.fetch("lotes", JoinType.LEFT); // Esto asegura que los lotes se carguen al mismo tiempo

            // Ordenamos por el ID de la producción en orden descendente
            cq.select(root).where(estadoPredicate).orderBy(cb.desc(root.get("idProduccion")));

            // Crear la consulta y obtener el primer resultado
            TypedQuery<Produccion> query = em.createQuery(cq);
            query.setMaxResults(1); // Solo queremos el primer resultado (la última producción activa)

            // Retornar la última producción activa, o null si no existe
            return query.getResultList().isEmpty() ? null : query.getResultList().get(0);
        } finally {
            em.close();
        }
    }

}
