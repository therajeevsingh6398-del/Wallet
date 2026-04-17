package com.example.wallet.service;

import com.example.wallet.dto.WalletRequestDTO;
import com.example.wallet.entity.Wallet;
import com.example.wallet.repository.WalletRepository;
import com.example.wallet.exception.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;

    public WalletServiceImpl(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Override
    @Transactional
    public void processTransaction(WalletRequestDTO request) {
        int updatedRows;
        if ("DEPOSIT".equalsIgnoreCase(request.getOperationType())) {
            updatedRows = walletRepository.deposit(request.getWalletId(), request.getAmount());
            if (updatedRows == 0) throw new WalletNotFoundException("Wallet not found");
        } else {
            updatedRows = walletRepository.withdraw(request.getWalletId(), request.getAmount());
            if (updatedRows == 0) {
                if (!walletRepository.existsById(request.getWalletId())) 
                    throw new WalletNotFoundException("Wallet not found");
                else 
                    throw new InsufficientFundsException("Insufficient funds");
            }
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Wallet getWallet(UUID walletId) {
        return walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));
    }
}