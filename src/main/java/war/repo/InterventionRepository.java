package war.repo;

import war.jpa.JpaUtil;
import war.model.Intervention;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;

public class InterventionRepository {

  public List<Intervention> findAll() {
    EntityManager em = JpaUtil.getEntityManager();
    List<Intervention> list = em.createQuery(
      "SELECT i FROM Intervention i ORDER BY i.id DESC", Intervention.class
    ).getResultList();
    em.close();
    return list;
  }

  public Intervention findById(long id){
    EntityManager em = JpaUtil.getEntityManager();
    Intervention i = em.find(Intervention.class, id);
    em.close();
    return i;
  }

  public void save(Intervention i){
    EntityManager em = JpaUtil.getEntityManager();
    em.getTransaction().begin();
    if (i.getId()==0) em.persist(i); else em.merge(i);
    em.getTransaction().commit();
    em.close();
  }

  public void delete(long id){
    EntityManager em = JpaUtil.getEntityManager();
    em.getTransaction().begin();
    Intervention i = em.find(Intervention.class, id);
    if (i!=null) em.remove(i);
    em.getTransaction().commit();
    em.close();
  }

  // Génère AANNNN (AA=année sur 2 chiffres, NNNN=ordre dans l'année)
  public String nextNumero(){
    int aa = LocalDate.now().getYear() % 100;
    EntityManager em = JpaUtil.getEntityManager();
    Long countYear = em.createQuery(
      "SELECT COUNT(i) FROM Intervention i WHERE FUNCTION('YEAR', i.dateDemande) = :y", Long.class
    ).setParameter("y", LocalDate.now().getYear()).getSingleResult();
    em.close();
    long seq = (countYear==null?0:countYear) + 1;
    return String.format("%02d%04d", aa, seq);
  }
}
