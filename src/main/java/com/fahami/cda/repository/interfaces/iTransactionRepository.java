package com.fahami.cda.repository.interfaces;

import com.fahami.cda.entity.Transaction;

import java.util.Map;

public interface iTransactionRepository {
    /**
     * Méthode pour enregistrer un nouveau transaction
     * @param transaction L'objet transaction à enregistrer
     */
    void save(Transaction transaction);

    /**
     * Méthode pour supprimer une transaction
     * @param id L'ID de la transaction à supprimer
     * @return true si transaction supprimée, sinon false
     */
    boolean remove(int id);
    /**
     * Méthode pour rechercher une transaction à l'aide de son ID
     * @param id L'ID de la transaction
     * @return L'objet transaction recherché
     */
    Transaction findById(int id);

    /**
     * Méthode pour récuperer toutes les transactions
     * @return Une map contenant chaque identifiant de la transaction associé à sa transaction
     */
    Map<Integer, Transaction> findAll();

    /**
     * Méthode pour mettre à jour une transaction
     * @param transaction L'objet transaction à jour à garder
     * @return Une booléenne true si la transaction mise à jour, sinon false
     */
    boolean update(Transaction transaction);
}
