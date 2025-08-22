package com.micro.transaction.service;

import com.micro.transaction.client.DataServiceClient;
import com.micro.transaction.model.Transaction;
import com.micro.transaction.model.LocationModel;
import com.micro.transaction.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final DataServiceClient dataServiceClient;
    private final TransactionRepository transactionRepository;

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Optional<Transaction> getTransactionById(Integer id) {
        return transactionRepository.findById(id);
    }

    public List<Transaction> getTransactionsByUserId(Integer userId) {
        return transactionRepository.findByUserId(userId);
    }

    public Transaction createTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public LocationModel createLocation(LocationModel location) {
        return dataServiceClient.createLocation(location);
    }
}
