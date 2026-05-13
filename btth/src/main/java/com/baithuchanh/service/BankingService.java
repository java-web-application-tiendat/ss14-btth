package com.baithuchanh.service;

import com.baithuchanh.entity.Account;
import com.baithuchanh.entity.TransactionLog;
import com.baithuchanh.repository.AccountRepository;
import com.baithuchanh.repository.TransactionLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@Transactional
public class BankingService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionLogRepository logRepository;

    public void transferMoney(Long fromId, Long toId, double amount) {
        Account from = accountRepository.findById(fromId);
        Account to = accountRepository.findById(toId);

        if (from == null || to == null) {
            throw new RuntimeException("Account not found");
        }

        if (from.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        // Trừ tiền
        from.setBalance(from.getBalance() - amount);
        accountRepository.update(from);

        // Giả lập lỗi để test rollback (có thể comment lại)
        // if (true) throw new RuntimeException("System error during transfer");

        // Cộng tiền
        to.setBalance(to.getBalance() + amount);
        accountRepository.update(to);

        // Lưu log
        TransactionLog log = new TransactionLog();
        log.setFromAccountId(fromId);
        log.setToAccountId(toId);
        log.setAmount(amount);
        log.setStatus("SUCCESS");
        log.setCreatedAt(LocalDateTime.now());

        logRepository.save(log);
    }
}
