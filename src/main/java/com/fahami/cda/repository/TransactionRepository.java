package com.fahami.cda.repository;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Predicate;

import com.fahami.cda.entity.Transaction;
import com.fahami.cda.repository.interfaces.iRepository;
import com.fahami.cda.repository.interfaces.iTransactionRepository;

public class TransactionRepository implements iTransactionRepository, iRepository{
    // Les propriétés
    private Map<Integer, Transaction> transactionsInMemory = new TreeMap<>();
    
    // Les getter et setter de la map des clients en mémoire
    public Map<Integer,Transaction> getTransactionsInMemory() {
        return Collections.unmodifiableMap(this.transactionsInMemory); // retourner une vue non modifiable de la map
    }

    public void setTransactionsInMemory(Map<Integer,Transaction> transactionsInMemory) {
        this.transactionsInMemory = transactionsInMemory;
    }

    // Les méthodes CRUD
    @Override
    public void save(Transaction transaction){
        // Vérifier si une transaction avec la même réference existe
        Predicate<Transaction> isEqual = t -> t.getReference() == transaction.getReference(); // prédicat pour transactions similaires au nouveau

        // Ajouter le client s'il est nouveau
        if(!getTransactionsInMemory().values().stream()
        .anyMatch(isEqual)){
            Integer id = generateId();
            transaction.setId(id);

            transactionsInMemory.put(id, transaction);
        }
    }

    @Override
    public Map<Integer, Transaction> findAll(){
            return getTransactionsInMemory();
    }


    @Override
    public boolean update(Transaction transaction) {
        if(getTransactionsInMemory().containsKey(transaction.getId())){
            transactionsInMemory.put(transaction.getId(), transaction);
            return true;
        }
        
        return false;
    }

    @Override
    public Transaction findById(int id) {
       // Rechercher le client par son Id
        // Le retourner s'il est présent
       if(getTransactionsInMemory().containsKey(id)){
        return getTransactionsInMemory().get(id);
       }
    
       // Si client non trouvé, renvoyer null
       return null;
    }

    @Override
    public boolean remove(int id) {
        // Vérifier si la transaction existe
        // Si oui le supprimer
        if(getTransactionsInMemory().remove(id) != null){
            return true;
        };
        return false;
    }

    @Override
    public Integer generateId() {
    // Vérifier si la map n'est pas vide
        if(getTransactionsInMemory().isEmpty()){
            return 1;
        }

        // Rechercher l'index le plus élevé
        int maxKey = Integer.MIN_VALUE;
         for (Integer key : getTransactionsInMemory().keySet()) {
            if (key > maxKey) {
                maxKey = key;
            }
        }

        return ++maxKey;
    }
}
