package com.fahami.cda;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;

import com.fahami.cda.entity.Client;
import com.fahami.cda.entity.Transaction;
import com.fahami.cda.entity.enumeration.TransactionType;
import com.fahami.cda.repository.ClientRepository;
import com.fahami.cda.repository.TransactionRepository;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // Instancier un générateur de nombre aléatoire
        Random ramdomNumber = new Random();

        //Récuperer les repository des entités Transaction et Client
        TransactionRepository transactionRepository = new TransactionRepository();
        ClientRepository clientRepository = new ClientRepository(); 

        // Créer 5 clients 
        Client jean = new Client("Jean", "Bertrand", "jean-b@email.com");
        Client gustave = new Client("Gustave", "Pierre", "gustave-b@email.com");
        Client gael = new Client("Gaël", "Monterro", "gael-m@email.com");
        Client herve = new Client("Hervé", "Bertrand", "herve-b@email.com");
        Client yves = new Client("Yves", "Fabien", "yves-fab@email.com");

        // Enregistrer les objets clients en mémoire
        clientRepository.save(jean);
        clientRepository.save(gustave);
        clientRepository.save(gael);
        clientRepository.save(herve);
        clientRepository.save(yves);

        IO.println(gael);
        // Génerer une liste de 20 transactions pour 5 clients differents de moins de 3 mois
       // Liste des clients
        List<Client> clients = new ArrayList<>();
        clients.add(yves);
        clients.add(jean);
        clients.add(gustave);
        clients.add(gael);
        clients.add(herve);

        // Liste des énumérations
        List<TransactionType> enumTransactionTypes = Arrays.asList(TransactionType.values());
        enumTransactionTypes.stream()
                            .forEach(IO::println);

        // IO.println(clients.get(0));

        // Transaction transaction1 = new Transaction(gael, TransactionType.Achat, 12.5);
        
        // Générer 20 transactions aléatoires
        for(int i = 0; i < 20; i++){
            Double price;
            do {
                price = Math.round(ramdomNumber.nextDouble(101)*100.0)/100.0;   
            } while (price == 0.0);

            Transaction transaction = new Transaction();
            transaction.setClient(clients.get(ramdomNumber.nextInt(5)));
            transaction.setAmount(price);
            transaction.setReference("TX" + "-" + DateTimeFormatter.ISO_LOCAL_DATE.format(LocalDate.now()) + ramdomNumber.nextInt(100000)); // Générer une réference avec une partie stable et une partie aléatoire
            transaction.setTransactionType(enumTransactionTypes.get(ramdomNumber.nextInt(3)));
            transaction.setCreatedAt(LocalDateTime.now());

            // IO.println(transaction);
            // IO.println(i);
            transactionRepository.save(transaction);
        }

        // Afficher toutes les transactions
        Map<Integer, Transaction> transactions = transactionRepository.findAll();
        for (Map.Entry<Integer, Transaction> entry : transactions.entrySet()) {
            // Integer key = entry.getKey();
            Transaction value = entry.getValue();

            IO.println(value);
        }    
    }
}