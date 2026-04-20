//package war.repo;
//
//import war.model.Client;
//import java.util.*;
//import java.util.concurrent.atomic.AtomicLong;
//
//public class ClientRepository {
//    private static final ClientRepository INSTANCE = new ClientRepository();
//    public static ClientRepository get(){ return INSTANCE; }
//
//    private final Map<Long, Client> data = new LinkedHashMap<>();
//    private final AtomicLong seq = new AtomicLong(1);
//
//    private ClientRepository(){
//        // Données de démo
//        save(new Client(0,"C001","ACME SA","10 rue X, Paris","contact@acme.fr","0202030405","VIP"));
//        save(new Client(0,"C002","Globex","20 av Y, Lyon","info@globex.com","0607080910",""));   // CHANGE ID
//    }
//
//    public List<Client> findAll(){ return new ArrayList<>(data.values()); }
//    public Client findById(long id){ return data.get(id); }
//
//    public Client save(Client c){
//        if(c.getId()==0){ c.setId(seq.getAndIncrement()); }     // Si Id = 0, on prend le premier Id disponible.
//        data.put(c.getId(), c);
//        return c;
//    }
//    public void delete(long id){ data.remove(id); }
//}


package war.repo;

import war.jpa.JpaUtil;
import war.model.Client;
import jakarta.persistence.EntityManager;
import java.util.List;

public class ClientRepository {

    public List<Client> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        List<Client> list = em.createQuery("SELECT c FROM Client c", Client.class).getResultList();
        em.close();
        return list;
    }

    public Client findById(long id) {
        EntityManager em = JpaUtil.getEntityManager();
        Client c = em.find(Client.class, id);
        em.close();
        return c;
    }

    public void save(Client c) {
        EntityManager em = JpaUtil.getEntityManager();
        em.getTransaction().begin();
        if (c.getId() == 0)
            em.persist(c);
        else
            em.merge(c);
        em.getTransaction().commit();
        em.close();
    }

    public void delete(long id) {
        EntityManager em = JpaUtil.getEntityManager();
        em.getTransaction().begin();
        Client c = em.find(Client.class, id);
        if (c != null) em.remove(c);
        em.getTransaction().commit();
        em.close();
    }
}


