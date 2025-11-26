package com.fahami.cda.entity;

import java.time.LocalDateTime;

import com.fahami.cda.entity.enumeration.TransactionType;

public class Transaction {
    // Les propriétés
    private int id;
    private Client client;
    private Double amount;
    private TransactionType transactionType;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Les constructeurs
    public Transaction(){

    }

    public Transaction(Client client, TransactionType transactionType, Double amount){
        this.client = client;
        this.transactionType = transactionType;
        this.amount = amount;
    }

    // Les getters et setters
    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Client getClient() {
        return this.client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Double getAmount() {
        return this.amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public TransactionType getTransactionType() {
        return this.transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    // La surchage des méthodes toString(), hashCode(), et equals()

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", client=" + client +
                ", amount=" + amount +
                ", transactionType=" + transactionType +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Transaction that)) return false;

        return client.equals(that.client) && amount.equals(that.amount) && transactionType == that.transactionType && createdAt.equals(that.createdAt);
    }

    @Override
    public int hashCode() {
        int result = client.hashCode();
        result = 31 * result + amount.hashCode();
        result = 31 * result + transactionType.hashCode();
        result = 31 * result + createdAt.hashCode();
        return result;
    }
}
