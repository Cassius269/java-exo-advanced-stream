package com.fahami.cda.entity.interfaces;

import com.fahami.cda.entity.Transaction;
import com.fahami.cda.exception.NullTypeException;

public interface iClient {
    /**
     * Méthode pour ajouter ajouter une transaction à un client
     * @param transaction L'objet transaction à lier à un client
     */
    void addTransaction(Transaction transaction);

    /**
     * Méthode pour supprimer une transaction à un client
     * @param transaction L'objet transaction à délier d'un client
     */
    void removeTransaction(Transaction transaction)throws NullTypeException;
}
