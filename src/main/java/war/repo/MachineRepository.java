package war.repo;

import war.jpa.JpaUtil;
import war.model.Machine;
import jakarta.persistence.EntityManager;
import java.util.List;

public class MachineRepository {
  public List<Machine> findAll() {
    EntityManager em = JpaUtil.getEntityManager();
    List<Machine> list = em.createQuery("SELECT m FROM Machine m", Machine.class).getResultList();
    em.close();
    return list;
  }
  public Machine findById(long id) {
    EntityManager em = JpaUtil.getEntityManager();
    Machine m = em.find(Machine.class, id);
    em.close();
    return m;
  }
  public void save(Machine m) {
    EntityManager em = JpaUtil.getEntityManager();
    em.getTransaction().begin();
    if (m.getId()==0) em.persist(m); else em.merge(m);
    em.getTransaction().commit();
    em.close();
  }
  public void delete(long id) {
	  EntityManager em = JpaUtil.getEntityManager();
	  em.getTransaction().begin();
	  Machine m = em.find(Machine.class, id);
	  if (m != null) em.remove(m);
	  em.getTransaction().commit();
	  em.close();
	}

}

