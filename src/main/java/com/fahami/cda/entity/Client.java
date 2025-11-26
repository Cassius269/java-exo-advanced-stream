package com.fahami.cda.entity;

import java.util.List;

public class Client {
    // Les propriétés
    private int id;
    private String firstname;
    private String lastname;
    private String email;
    private List<Transaction> transactions;

    // Les constructeurs
    // Le constructeur vide
    public Client(){

    };

    // Le constructeur plein
    public Client(String firstname, String lastname, String email){
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
    }

    // Les getters et setters

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstname() {
        return this.firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return this.lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    
    public List<Transaction> getTransactions() {
        return this.transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    // Surcharge des méthodes toString(), equals, hashCode()

    @Override
    public String toString() {
        return "Client{" +
                "firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Client client)) return false;

        return email.equals(client.email);
    }

    @Override
    public int hashCode() {
        return email.hashCode();
    }
}
