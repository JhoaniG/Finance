package com.example.financemanagement.impl;

import com.example.financemanagement.dto.TransactionDTO;
import com.example.financemanagement.entity.Transaction;
import com.example.financemanagement.entity.User;
import com.example.financemanagement.entity.Category;
import com.example.financemanagement.repository.TransactionRepository;
import com.example.financemanagement.repository.UserRepository;
import com.example.financemanagement.repository.CategoryRepository;
import com.example.financemanagement.service.TransactionService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
                                  UserRepository userRepository,
                                  CategoryRepository categoryRepository,
                                  ModelMapper modelMapper) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public TransactionDTO createTransaction(TransactionDTO transactionDTO) {
        Transaction transaction = modelMapper.map(transactionDTO, Transaction.class);

        // Asociar user y category
        if (transactionDTO.getUserId() != null) {
            User user = userRepository.findById(transactionDTO.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + transactionDTO.getUserId()));
            transaction.setUserid(user);
        }

        if (transactionDTO.getCategoryId() != null) {
            Category category = categoryRepository.findById(transactionDTO.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found with id: " + transactionDTO.getCategoryId()));
            transaction.setCategory(category);
        }

        transaction = transactionRepository.save(transaction);
        return modelMapper.map(transaction, TransactionDTO.class);
    }

    @Override
    public TransactionDTO getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .map(transaction -> modelMapper.map(transaction, TransactionDTO.class))
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
    }

    @Override
    public TransactionDTO updateTransaction(Long id, TransactionDTO transactionDTO) {
        if (transactionRepository.existsById(id)) {
            Transaction transaction = modelMapper.map(transactionDTO, Transaction.class);
            transaction.setIdTransaction(id);

            // Reasociar user y category en update
            if (transactionDTO.getUserId() != null) {
                User user = userRepository.findById(transactionDTO.getUserId())
                        .orElseThrow(() -> new RuntimeException("User not found with id: " + transactionDTO.getUserId()));
                transaction.setUserid(user);
            }

            if (transactionDTO.getCategoryId() != null) {
                Category category = categoryRepository.findById(transactionDTO.getCategoryId())
                        .orElseThrow(() -> new RuntimeException("Category not found with id: " + transactionDTO.getCategoryId()));
                transaction.setCategory(category);
            }

            transaction = transactionRepository.save(transaction);
            return modelMapper.map(transaction, TransactionDTO.class);
        } else {
            throw new RuntimeException("No se encontró la transacción con id: " + id);
        }
    }

    @Override
    public void deleteTransaction(Long id) {
        if (transactionRepository.existsById(id)) {
            transactionRepository.deleteById(id);
        } else {
            throw new RuntimeException("No se encontró la transacción con id: " + id);
        }
    }

    @Override
    public TransactionDTO findTransactionByDescription(String description) {
       return  null;
    }

    @Override
    public List<TransactionDTO> getAllTransactions() {
        List<Transaction> transactions=transactionRepository.findAll();
        return transactions.stream().map(transaction->modelMapper
                .map(transaction, TransactionDTO.class))
                .collect(java.util.stream.Collectors.toList());
    }
}
