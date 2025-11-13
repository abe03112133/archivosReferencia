package persistencia;

import logica.Usuarios.Usuario;
import logica.Usuarios.PuestoEmpleado;
import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.persistence.criteria.*;
import logica.Usuarios.Permiso;
import persistencia.exceptions.NonexistentEntityException;

public class UsuarioJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public UsuarioJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public UsuarioJpaController() {
        this.emf = Persistence.createEntityManagerFactory("SSReportPU");
    }

    public void create(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(usuario); // Persistir Usuario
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

    public void edit(Usuario usuario) throws NonexistentEntityException, Exception {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario entity cannot be null.");
        }
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            usuario = em.merge(usuario); // Merge actualiza el Usuario
            em.getTransaction().commit();
        } catch (EntityNotFoundException enfe) {
            throw new NonexistentEntityException("The Usuario with id " + usuario.getIdEmpleado() + " no longer exists.", enfe);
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
            Usuario usuario;
            try {
                usuario = em.getReference(Usuario.class, id);
                usuario.getIdEmpleado(); // Comprobamos si el usuario existe
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The Usuario with id " + id + " no longer exists.", enfe);
            }
            em.remove(usuario); // Eliminamos el Usuario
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

    public List<Usuario> findUsuarioEntities() {
        return findUsuarioEntities(true, -1, -1);
    }

    public List<Usuario> findUsuarioEntities(int maxResults, int firstResult) {
        return findUsuarioEntities(false, maxResults, firstResult);
    }

    private List<Usuario> findUsuarioEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Usuario> cq = cb.createQuery(Usuario.class);
            Root<Usuario> root = cq.from(Usuario.class);
            cq.select(root); // Seleccionar todos los usuarios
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

    public Usuario findUsuario(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Usuario.class, id);
        } finally {
            em.close();
        }
    }

    public Usuario findUsuarioByNoEmpleado(int noEmpleado) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Usuario> cq = cb.createQuery(Usuario.class);
            Root<Usuario> root = cq.from(Usuario.class);
            cq.select(root).where(cb.equal(root.get("noEmpleado"), noEmpleado));
            TypedQuery<Usuario> query = em.createQuery(cq);

            List<Usuario> resultados = query.getResultList();
            return resultados.isEmpty() ? null : resultados.get(0);
        } finally {
            em.close();
        }
    }

    public int getUsuarioCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Usuario> root = cq.from(Usuario.class);
            cq.select(cb.count(root)); // Contamos todos los usuarios
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    // Método para obtener usuarios por su estado (activo/inactivo)
    public List<Usuario> findUsuarioByStatus(boolean status) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Usuario> cq = cb.createQuery(Usuario.class);
            Root<Usuario> root = cq.from(Usuario.class);
            cq.select(root).where(cb.equal(root.get("status"), status)); // Filtramos por estado
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    // Método para obtener usuarios por puesto
    public List<Usuario> findUsuarioByPuesto(PuestoEmpleado puesto) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Usuario> cq = cb.createQuery(Usuario.class);
            Root<Usuario> root = cq.from(Usuario.class);
            Join<Usuario, PuestoEmpleado> puestoJoin = root.join("puesto", JoinType.INNER); // Join con PuestoEmpleado
            cq.select(root).where(cb.equal(puestoJoin.get("idPuesto"), puesto.getIdPuesto())); // Filtramos por puesto
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    // Método para obtener usuarios por fecha de ingreso
    public List<Usuario> findUsuarioByIngreso(Date ingreso) {
        EntityManager em = getEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Usuario> cq = cb.createQuery(Usuario.class);
            Root<Usuario> root = cq.from(Usuario.class);
            Predicate fechaPredicate = cb.equal(root.get("ingreso"), ingreso); // Filtramos por ingreso
            cq.select(root).where(fechaPredicate);
            Query q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Permiso> findPermisosToUsuario(int idUsuario) {
        EntityManager em = getEntityManager();
        try {
            // Buscar al usuario por su ID
            Usuario usuario = em.find(Usuario.class, idUsuario);

            if (usuario != null) {
                // Verificar si el usuario tiene permisos asignados
                if (usuario.getPermisos() != null && !usuario.getPermisos().isEmpty()) {
                    return usuario.getPermisos();
                } else {
                    System.out.println("El usuario no tiene permisos asignados.");
                    return new ArrayList<>(); // Retorna una lista vacía si no tiene permisos
                }
            } else {
                return null;
            }
        } catch (Exception e) {
            System.out.println("Error al obtener permisos del usuario: " + e.getMessage());
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }

}
