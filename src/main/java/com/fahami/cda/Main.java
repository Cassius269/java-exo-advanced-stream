package com.fahami.cda;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
        Map<Integer,Client> clients = clientRepository.findAll();
        List<Integer> clientIDs = new ArrayList<>(clients.keySet()); // stocker les ID dans une liste
        Long countClients = clients.values().stream()
                            .count();

        clientRepository.findAll().values().stream()
            .forEach(c -> IO.println(c));

        IO.println("compteur des clients: " + countClients);

        // Liste des énumérations
        List<TransactionType> enumTransactionTypes = Arrays.asList(TransactionType.values());
        enumTransactionTypes.stream()
                            .forEach(IO::println);

        // Transaction transaction1 = new Transaction(gael, TransactionType.Achat, 12.5);
        
        // Générer 20 transactions aléatoires
        for(int i = 0; i < 20; i++){
            Double price;
            do {
                price = Math.round(ramdomNumber.nextDouble(101)*100.0)/100.0;   
            } while (price == 0.0);

            Transaction transaction = new Transaction();
            transaction.setClient(clients.get(ramdomNumber.nextInt(clientIDs.size()) + 1)); 
            transaction.setAmount(price);
            transaction.setReference("TX" + "-" + DateTimeFormatter.ISO_LOCAL_DATE.format(LocalDate.now()) + ramdomNumber.nextInt(100000)); // Générer une réference avec une partie stable et une partie aléatoire
            transaction.setTransactionType(enumTransactionTypes.get(ramdomNumber.nextInt(3)));
            transaction.setCreatedAt(LocalDateTime.now());

            // IO.println(transaction);
            transactionRepository.save(transaction);
        }

        // Afficher toutes les transactions
        Map<Integer, Transaction> transactions = transactionRepository.findAll();
        for (Map.Entry<Integer, Transaction> entry : transactions.entrySet()) {
            // Integer key = entry.getKey();
            Transaction value = entry.getValue();

            // IO.println(value);
        } 
        
        // Regrouper les transactions par client
       Map<Integer, List<Transaction>> transactionsPerClient = transactions.values().stream()
                                    .collect(Collectors.groupingBy(t -> t.getClient().getId())); 

        IO.println("\n\n --------------- Transactions par client ----------------------- \n\n");
        for(Map.Entry<Integer, List<Transaction>> entry : transactionsPerClient.entrySet()){
                Integer id = entry.getKey();
                List<Transaction> t = entry.getValue();

                IO.println(id + " : " + t);
        }

        // Autre écriture simple d'itération de Map des transactions par client à l'aide de la programmation fonctionnelle
        transactionsPerClient.forEach((id, transaction) -> IO.println(id + " : " + transaction));

        // Calcul du montant total des transactions par client
        Map<Integer, Double> sumPerClient = transactions.values().stream()
                                            .collect(Collectors.groupingBy(t -> t.getClient().getId(), 
                                                Collectors.summingDouble(Transaction::getAmount)));
            
        IO.println("Montant total des transactions par client :");
        sumPerClient.forEach((id, total) -> IO.println(id + " -> " + total + " EUR (" + clients.get(id).getFirstname() + ")"));                   
    
        // Calculer le montant moyen pour chaque type de transition
        DoubleSummaryStatistics result = transactions.values().stream()
                                        .collect(Collectors.summarizingDouble(Transaction::getAmount));

        IO.println("Statistiques globales des transactions : " + result);

        // Pour chaque type de transaction, sortir les statistiques
        Map<Enum, DoubleSummaryStatistics> resultSales = transactions.values().stream()
                                        .collect(Collectors.groupingBy(t -> t.getTransactionType(), Collectors.summarizingDouble(t -> t.getAmount())));
        
                                        IO.println("Statistiques de chaque type de transaction : ");
        resultSales.forEach((enumeration, transact) -> IO.println(enumeration + " : " + transact));

        // Trier le top 3 des clients ayant dépensé le plus 
        Map<Client, Double> clientsTransactionsSum = transactions.values().stream()
                                            .collect(Collectors.groupingBy(t -> t.getClient(), Collectors.summingDouble(Transaction::getAmount)));

        Stream top3clients = clientsTransactionsSum.values().stream()
                    .sorted((c1, c2) -> c2.compareTo(c1))
                    .limit(3);

                    IO.println(clientsTransactionsSum.getClass().getName());
        clientsTransactionsSum.forEach((c, t) -> IO.println(c + " : " + t));
        
    IO.println("\n\nLe TOP3 des clients des clients ayant le plus dépensé : \n");

        top3clients.forEach( sum -> {
            for(Map.Entry<Client, Double> entry : clientsTransactionsSum.entrySet()){
                        if(entry.getValue() == sum ){
                            IO.println(entry.getKey());
                        }
                    }
        });

        // Proposition de solution élégante sans boucle forEach native
        IO.println("Le top 3 des clients ayant le plus dépensé : ");
        clientsTransactionsSum.entrySet().stream()
                            .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue())) // tri par valeur desc
                            .limit(3)
                            .forEach(entry -> IO.println(
                                entry.getKey().getFirstname() + " : " + entry.getValue() + " EUR"
        ));
            
    }
}