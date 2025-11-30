package com.fahami.cda.repository;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Predicate;

import com.fahami.cda.entity.Client;
import com.fahami.cda.repository.interfaces.iClientRepository;
import com.fahami.cda.repository.interfaces.iRepository;

public class ClientRepository implements iClientRepository, iRepository {
    // Les propriétés
    private Map<Integer, Client> clientsInMemory = new TreeMap<>();

    // Les getter et setter de la map des clients en mémoire
    public Map<Integer,Client> getClientsInMemory() {
        return Collections.unmodifiableMap(this.clientsInMemory); // retourner une vue non modifiable de la map
    }

    public void setClientsInMemory(Map<Integer,Client> clientsInMemory) {
        this.clientsInMemory = clientsInMemory;
    }

    // Les méthodes CRUD
    @Override
    public void save(Client client){
        // Vérifier si un client avec le même mail n'est pas présent
        Predicate<Client> isEqual = c -> c.getEmail().equals(client.getEmail()); // prédicat pour clients similaires au nouveau

        // Ajouter le client s'il est nouveau
        if(!getClientsInMemory().values().stream()
        .anyMatch(isEqual)){
            Integer id = generateId();
            client.setId(id);

            clientsInMemory.put(id, client);
        }
    }

    @Override
    public Map<Integer, Client> findAll(){
            return getClientsInMemory();
    }


    @Override
    public boolean update(Client client) {
        if(getClientsInMemory().containsKey(client.getId())){
            clientsInMemory.put(client.getId(), client);
            return true;
        }
        
        return false;
    }

    @Override
    public Client findById(int id) {
       // Rechercher le client par son Id
        // Le retourner s'il est présent
       if(getClientsInMemory().containsKey(id)){
        return getClientsInMemory().get(id);
       }
    
       // Si client non trouvé, renvoyer null
       return null;
    }

    @Override
    public boolean remove(int id) {
        // Vérifier si le client existe
        // Si oui le supprimer
        if(getClientsInMemory().remove(id) != null){
                    return true;
        };
        return false;
    }

    @Override
    public Integer generateId() {
    // Vérifier si la map n'est pas vide
        if(getClientsInMemory().isEmpty()){
            return 1;
        }

        // Rechercher l'index le plus élevé
        int maxKey = Integer.MIN_VALUE;
         for (Integer key : getClientsInMemory().keySet()) {
            if (key > maxKey) {
                maxKey = key;
            }
        }

        return ++maxKey;
    }
}