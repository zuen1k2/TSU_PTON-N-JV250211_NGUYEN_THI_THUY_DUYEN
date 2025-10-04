package com.example.final_exam_javaweb.repository.imp;

import com.example.final_exam_javaweb.model.entity.Flight;
import com.example.final_exam_javaweb.repository.FlightRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
@Transactional
public class FlightRepositoryImp implements FlightRepository {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<Flight> findAll() {
        return entityManager.createQuery("from Flight", Flight.class).getResultList();
    }
    @Override
    public Flight findById(int id) {
        String hql = "SELECT f FROM Flight f WHERE f.id = :id";
        List<Flight> results = entityManager.createQuery(hql, Flight.class)
                .setParameter("id", id)
                .getResultList();
        return results.isEmpty() ? null : results.get(0);
    }
    @Override
    public boolean save(Flight flight) {
        try{
            entityManager.persist(flight);
            return true;
        }catch (Exception e){
            e.printStackTrace();
       }
        return false;
    }
    @Override
    public boolean update(Flight flight) {
        try{
            entityManager.merge(flight);
            return true;

        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

}
