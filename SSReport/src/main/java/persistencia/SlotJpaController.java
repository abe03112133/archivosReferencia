package persistencia;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import javax.persistence.criteria.*;
import logica.Produccion.*;
import persistencia.exceptions.NonexistentEntityException;

public class SlotJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public SlotJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public SlotJpaController() {
        this.emf = Persistence.createEntityManagerFactory("SSReportPU");
    }

    public void create(Slot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Slot entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(slot);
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

    public void edit(Slot slot) throws NonexistentEntityException, Exception {
        if (slot == null) {
            throw new IllegalArgumentException("Slot entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            slot = em.merge(slot);
            em.getTransaction().commit();
        } catch (EntityNotFoundException enfe) {
            throw new NonexistentEntityException("The slot with id " + slot.getIdSlot() + " no longer exists.", enfe);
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
            Slot slot;
            try {
                slot = em.getReference(Slot.class, id);
                slot.getIdSlot();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The slot with id " + id + " no longer exists.", enfe);
            }
            em.remove(slot);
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

    public List<Slot> findSlotEntities() {
        return findSlotEntities(true, -1, -1);
    }

    public List<Slot> findSlotEntities(int maxResults, int firstResult) {
        return findSlotEntities(false, maxResults, firstResult);
    }

    private List<Slot> findSlotEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Slot> cq = em.getCriteriaBuilder().createQuery(Slot.class);
            cq.select(cq.from(Slot.class));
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

    public Slot findSlot(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Slot.class, id);
        } finally {
            em.close();
        }
    }

    public int getSlotCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
            Root<Slot> rt = cq.from(Slot.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    public List<Slot> findSlotByTipo(boolean tipo) {
        EntityManager em = getEntityManager();
        try {
            // Crear la consulta con el Criteria API
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Slot> cq = cb.createQuery(Slot.class);
            Root<Slot> slot = cq.from(Slot.class);

            // Filtrar por el tipo
            cq.select(slot).where(cb.equal(slot.get("tipo"), tipo));

            // Ejecutar la consulta
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Slot> findSlotByEstado(boolean estado) {
        EntityManager em = getEntityManager();
        try {
            // Crear la consulta con el Criteria API
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Slot> cq = cb.createQuery(Slot.class);
            Root<Slot> slot = cq.from(Slot.class);

            // Filtrar por el estado
            cq.select(slot).where(cb.equal(slot.get("estado"), estado));

            // Ejecutar la consulta
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Slot> findSlotsByTipoAndEstado(boolean tipo, boolean estado) {
        EntityManager em = getEntityManager();
        try {
            // Crear la consulta con el Criteria API
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Slot> cq = cb.createQuery(Slot.class);
            Root<Slot> slot = cq.from(Slot.class);

            // Filtrar por tipo y estado
            cq.select(slot)
                    .where(cb.equal(slot.get("tipo"), tipo),
                            cb.equal(slot.get("estado"), estado));

            // Ejecutar la consulta
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public void vaciarYDesplazarEspaciosPorCodigoSlot(String codSlot) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();

            // Crear CriteriaBuilder y CriteriaQuery
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Slot> cq = cb.createQuery(Slot.class);

            // Definir el root para la entidad Slot
            Root<Slot> slot = cq.from(Slot.class);

            // Agregar la condición de búsqueda por el código del slot
            cq.select(slot).where(cb.equal(slot.get("codSlot"), codSlot));

            // Ejecutar la consulta
            Slot foundSlot = em.createQuery(cq).getSingleResult();

            // Desasociar la Tarima del espacio #1 si está ocupado
            if (foundSlot.getEspacios()[0]) {
                Tarima tarimaEspacio1 = foundSlot.getTarima();  // Se obtiene la Tarima asociada al espacio #1
                foundSlot.setTarima(null);  // Desasociar la Tarima del espacio #1
            }

            // Desplazar las Tarimas de los demás espacios ocupados
            for (int i = 1; i < foundSlot.getEspacios().length; i++) {
                if (foundSlot.getEspacios()[i]) {  // Solo si el espacio está ocupado
                    // Mover la Tarima al espacio anterior
                    foundSlot.getEspacios()[i - 1] = true;  // Marcar el espacio anterior como ocupado
                    foundSlot.getEspacios()[i] = false;  // Vaciar el espacio actual

                    // Actualizar la Tarima en el Slot
                    Tarima tarima = foundSlot.getTarima();  // Obtener la Tarima asociada al espacio actual
                    foundSlot.setTarima(tarima);  // Asignar la Tarima al espacio anterior
                }
            }

            // Actualizar el Slot en la base de datos
            em.merge(foundSlot);

            em.getTransaction().commit();
        } catch (NoResultException e) {
            // Si no se encuentra un Slot con el código proporcionado
            System.out.println("No se encontró un slot con el código: " + codSlot);
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

}
