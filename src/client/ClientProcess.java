package client;

import java.io.*;
import java.net.*;
import java.util.Scanner;
import operation.Operation;

public class ClientProcess {
    public static void main(String[] args) throws ClassNotFoundException {
        String host = "localhost"; // Changez vers l'hôte du serveur si nécessaire
        int port = 1234; // Changez vers le port du serveur si nécessaire
        
        try (Socket s = new Socket(host, port);
             ObjectOutputStream output = new ObjectOutputStream(s.getOutputStream());
             ObjectInputStream input = new ObjectInputStream(s.getInputStream());
             Scanner scanner = new Scanner(System.in)) {
            
            // Recevoir l'ID du client du serveur
            Operation infoMessage = (Operation) input.readObject();
            System.out.println(infoMessage.getMessageErreur());
            int clientId = infoMessage.getClientId();
            
            while (true) {
                System.out.println("Entrez une opération (ex: 5 + 3) ou 'quit' pour quitter : ");
                String ligne = scanner.nextLine();
                
                if ("quit".equalsIgnoreCase(ligne.trim())) {
                    System.out.println("Déconnexion...");
                    break;
                }
                
                // Parser l'opération
                String[] parts = ligne.split(" ");
                if (parts.length != 3) {
                    System.out.println("Format invalide. Utilisez : nombre opérateur nombre");
                    continue;
                }
                
                try {
                    int op1 = Integer.parseInt(parts[0]);
                    String operateur = parts[1];
                    int op2 = Integer.parseInt(parts[2]);
                    
                    // Créer et envoyer l'opération
                    Operation operation = new Operation(op1, operateur, op2);
                    operation.setClientId(clientId);
                    output.writeObject(operation);
                    output.flush();
                    output.reset();
                    
                    // Recevoir la réponse
                    Operation reponse = (Operation) input.readObject();
                    if ("SUCCESS".equals(reponse.getStatus())) {
                        System.out.println("Résultat : " + reponse.getResultat());
                    } else if ("ERROR".equals(reponse.getStatus())) {
                        System.out.println("Erreur : " + reponse.getMessageErreur());
                    }
                    
                } catch (NumberFormatException e) {
                    System.out.println("Erreur : Les opérandes doivent être des entiers.");
                } catch (ClassNotFoundException e) {
                    System.err.println("Erreur de classe : " + e.getMessage());
                }
            }
            
        } catch (IOException e) {
            System.err.println("Erreur de communication : " + e.getMessage());
        }
    }
}