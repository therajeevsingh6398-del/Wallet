package com.example.wallet.service;

import com.example.wallet.dto.WalletRequestDTO;
import com.example.wallet.entity.Wallet;

import java.util.UUID;

public interface WalletService {
    
    void processTransaction(WalletRequestDTO request);
    
    Wallet getWallet(UUID walletId);
}