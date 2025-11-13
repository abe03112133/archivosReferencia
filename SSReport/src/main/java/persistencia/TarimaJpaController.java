package persistencia;

import logica.Produccion.Tarima;
import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.criteria.*;
import logica.Produccion.*;
import logica.Usuarios.Usuario;
import persistencia.exceptions.NonexistentEntityException;

public class TarimaJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public TarimaJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public TarimaJpaController() {
        this.emf = Persistence.createEntityManagerFactory("SSReportPU");
    }

    public void create(Tarima tarima) {
        if (tarima == null) {
            throw new IllegalArgumentException("Tarima entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(tarima);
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
    
     // Método para crear la tarima en un slot específico utilizando CriteriaQuery
    public boolean createTarimaInSlot(String codSlot, int codTarima, String horaAlmacen, String tipo, Produccion idProduccion,Usuario idEmpleado) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();

            // Crear CriteriaBuilder y CriteriaQuery para buscar el Slot por codSlot
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Slot> cq = cb.createQuery(Slot.class);
            Root<Slot> slotRoot = cq.from(Slot.class);

            // Definir la condición para buscar el slot por código
            Predicate codSlotPredicate = cb.equal(slotRoot.get("codSlot"), codSlot);
            cq.where(codSlotPredicate);

            // Ejecutar la consulta
            TypedQuery<Slot> query = em.createQuery(cq);
            List<Slot> resultados = query.getResultList();

            // Verificar si se encontró el Slot
            if (resultados.isEmpty()) {
                return false; // El slot no existe
            }

            Slot slot = resultados.get(0); // Tomar el primer (y único) resultado

            // Verificar si el slot está libre
            if (slot.isEstado()) {
                // El slot ya está ocupado
                return false;
            }

            // Verificar si hay espacio libre en el slot
            int espacioLibre = slot.obtenerSiguienteEspacioLibre();
            if (espacioLibre == -1) {
                // No hay espacio libre en el slot
                return false;
            }

            // Crear una nueva tarima
            Tarima tarima = new Tarima(codTarima, horaAlmacen, tipo, slot, idProduccion, idEmpleado);

            // Asignar la tarima al slot y marcar el espacio como ocupado
            slot.asignarEspacio(espacioLibre);
            slot.setEstado(true);  // El slot ahora está ocupado

            // Persistir la tarima en la base de datos
            em.persist(tarima);

            // Commit de la transacción
            em.getTransaction().commit();

            return true;  // La tarima fue creada correctamente
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al crear la tarima en el slot", e);
        } finally {
            em.close();
        }
    }
    
    

    public void edit(Tarima tarima) throws NonexistentEntityException, Exception {
        if (tarima == null) {
            throw new IllegalArgumentException("Tarima entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            tarima = em.merge(tarima);
            em.getTransaction().commit();
        } catch (EntityNotFoundException enfe) {
            throw new NonexistentEntityException("The tarima with id " + tarima.getIdTarima() + " no longer exists.", enfe);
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
            Tarima tarima;
            try {
                tarima = em.getReference(Tarima.class, id);
                tarima.getIdTarima();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The tarima with id " + id + " no longer exists.", enfe);
            }
            em.remove(tarima);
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

    public List<Tarima> findTarimaEntities() {
        return findTarimaEntities(true, -1, -1);
    }

    public List<Tarima> findTarimaEntities(int maxResults, int firstResult) {
        return findTarimaEntities(false, maxResults, firstResult);
    }

    private List<Tarima> findTarimaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Tarima> cq = em.getCriteriaBuilder().createQuery(Tarima.class);
            cq.select(cq.from(Tarima.class));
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

    public Tarima findTarima(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Tarima.class, id);
        } finally {
            em.close();
        }
    }

    public int getTarimaCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
            Root<Tarima> rt = cq.from(Tarima.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    /**
     * Find tarimas by tipo and fechaSurtido.
     *
     * @param tipo         The type of the tarima
     * @param fechaSurtido The date of the surtido
     * @return A list of Tarima entities matching the specified tipo and fechaSurtido
     */
    public List<Tarima> findTarimasByTipoAndFechaSurtido(String tipo, Date fechaSurtido) {
        EntityManager em = getEntityManager();
        try {
            // Crear la consulta con el Criteria API
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Tarima> cq = cb.createQuery(Tarima.class);
            Root<Tarima> tarima = cq.from(Tarima.class);

            // Filtrar por tipo y fechaSurtido
            Predicate tipoPredicate = cb.equal(tarima.get("tipo"), tipo);
            Predicate fechaPredicate = cb.equal(tarima.get("fechaSurtido"), fechaSurtido);

            cq.select(tarima).where(cb.and(tipoPredicate, fechaPredicate));

            // Ejecutar la consulta
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Find tarimas by produccion id.
     *
     * @param idProduccion The id of the produccion
     * @return A list of Tarima entities matching the specified produccion id
     */
    public List<Tarima> findTarimasByProduccion(int idProduccion) {
        EntityManager em = getEntityManager();
        try {
            // Crear la consulta con el Criteria API
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Tarima> cq = cb.createQuery(Tarima.class);
            Root<Tarima> tarima = cq.from(Tarima.class);

            // Filtrar por idProduccion
            Join<Tarima, Produccion> produccionJoin = tarima.join("idProduccion", JoinType.INNER);
            cq.select(tarima).where(cb.equal(produccionJoin.get("idProduccion"), idProduccion));

            // Ejecutar la consulta
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }
}
