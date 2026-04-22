package ra.edu.session13_ex05.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.edu.session13_ex05.model.entity.Prescription;

import java.util.List;

@Repository
public class PrescriptionRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Prescription> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Prescription", Prescription.class)
                .getResultList();
    }

    public void save(Prescription p) {
        Session session = sessionFactory.getCurrentSession();

        if (p.getId() == null) {
            session.persist(p);
        } else {
            session.merge(p);
        }
    }

    public List<Prescription> search(String code) {
        String hql = "FROM Prescription p WHERE p.patientCode LIKE :code";
        return sessionFactory.getCurrentSession()
                .createQuery(hql, Prescription.class)
                .setParameter("code", "%" + code + "%")
                .getResultList();
    }

    public void delete(Long id) {
        Session session = sessionFactory.getCurrentSession();

        Prescription p = session.find(Prescription.class, id);
        if (p != null) {
            session.remove(p);
        }
    }
}