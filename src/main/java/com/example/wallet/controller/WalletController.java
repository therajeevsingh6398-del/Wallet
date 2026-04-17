package com.example.wallet.controller;

import com.example.wallet.dto.WalletRequestDTO;
import com.example.wallet.entity.Wallet;
import com.example.wallet.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/wallet")
    public ResponseEntity<String> processTransaction(@Valid @RequestBody WalletRequestDTO request) {
        walletService.processTransaction(request);
        return ResponseEntity.ok("Transaction successful");
    }

    @GetMapping("/wallets/{walletId}")
    public ResponseEntity<Wallet> getWallet(@PathVariable UUID walletId) {
        return ResponseEntity.ok(walletService.getWallet(walletId));
    }
}