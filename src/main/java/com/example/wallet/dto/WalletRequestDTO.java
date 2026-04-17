package com.example.wallet.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.UUID;

public class WalletRequestDTO {
    @NotNull
    @JsonProperty("valletid")
    private UUID walletId;

    @NotNull
    private String operationType;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal amount;

    public UUID getWalletId() { return walletId; }
    public String getOperationType() { return operationType; }
    public BigDecimal getAmount() { return amount; }
}