package com.baithuchanh.repository;

import com.baithuchanh.entity.TransactionLog;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class TransactionLogRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(TransactionLog log) {
        entityManager.persist(log);
    }

    public List<TransactionLog> findAll() {
        return entityManager.createQuery("FROM TransactionLog ORDER BY createdAt DESC", TransactionLog.class)
                .getResultList();
    }
}
