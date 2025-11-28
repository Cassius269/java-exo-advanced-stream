package com.fahami.cda.repository.interfaces;

import java.util.List;
import java.util.Map;

import com.fahami.cda.entity.Client;

public interface iClientRepository {
    /**
     * Méthode pour enregistrer un nouveau client
     * @param client L'objet client à enregistrer
     */
    void save(Client client);

    /**
     * Méthode pour supprimer un client
     * @param id L'ID du client à supprimer
     * @return true si transaction supprimée, sinon false
     */
    boolean remove(int id);

    /**
     * Méthode pour rechercher un client à l'aide de son ID
     * @param id L'ID du client
     * @return L'objet client recherché
     */
    Client findById(int id);

    /**
     * Méthode pour récuperer tous les clients
     * @return Une map contenant chaque identifiant du client associé au client, ou une map vide si pas de client(s)
     */
    Map<Integer, Client> findAll();

    /**
     * Méthode pour mettre à jour un client
     * @param client L'objet client à jour à garder
     * @return Une booléenne true si client mis à jour, sinon false
     */
    boolean update(Client client);
}
