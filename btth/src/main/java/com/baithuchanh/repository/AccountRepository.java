package com.baithuchanh.repository;

import com.baithuchanh.entity.Account;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class AccountRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Account findById(Long id) {
        return entityManager.find(Account.class, id);
    }

    public void update(Account account) {
        entityManager.merge(account);
    }

    public List<Account> findAll() {
        return entityManager.createQuery("FROM Account", Account.class).getResultList();
    }
}
