package server;

import java.io.*;
import java.net.*;
import operation.Operation;

public class ClientThread extends Thread {
    private Socket socket;
    private int clientId;
    private ObjectInputStream input;
    private ObjectOutputStream output;
    
    public ClientThread(Socket socket, int clientId) {
        this.socket = socket;
        this.clientId = clientId;
    }
    
    @Override
    public void run() {
        try {
            output = new ObjectOutputStream(socket.getOutputStream());
            input = new ObjectInputStream(socket.getInputStream());
            
            // Envoyer le numéro au client
            Operation infoMessage = new Operation("Vous êtes le client n°" + clientId, clientId);
            output.writeObject(infoMessage);
            output.flush();
            output.reset();
            
            while (true) {
                try {
                    Operation operation = (Operation) input.readObject();
                    System.out.println("Opération reçue de client " + clientId + ": " + operation);
                    
                    // Calculs
                    switch (operation.getOperateur()) {
                        case "+": operation.setResultat(operation.getOperand1() + operation.getOperand2()); break;
                        case "-": operation.setResultat(operation.getOperand1() - operation.getOperand2()); break;
                        case "*": operation.setResultat(operation.getOperand1() * operation.getOperand2()); break;
                        case "/":
                            if (operation.getOperand2() != 0) {
                                operation.setResultat((double) operation.getOperand1() / operation.getOperand2());
                            } else {
                                operation.setMessageErreur("Division par zéro!");
                            }
                            break;
                        default: operation.setMessageErreur("Opérateur non valide: " + operation.getOperateur()); break;
                    }
                    
                    output.writeObject(operation);
                    output.flush();
                    output.reset();
                    
                    if ("SUCCESS".equals(operation.getStatus())) {
                        System.out.println("Résultat envoyé à client " + clientId + ": " + operation.getResultat());
                    } else {
                        System.out.println("Erreur envoyée à client " + clientId + ": " + operation.getMessageErreur());
                    }
                    
                } catch (EOFException e) {
                    System.out.println("Client " + clientId + " déconnecté.");
                    break;
                } catch (ClassNotFoundException e) {
                    System.err.println("Erreur classe pour client " + clientId + ": " + e.getMessage());
                }
            }
            
        } catch (IOException e) {
            System.err.println("Erreur communication avec client " + clientId + ": " + e.getMessage());
        } finally {
            try {
                if (input != null) input.close();
                if (output != null) output.close();
                if (socket != null) socket.close();
            } catch (IOException e) {
                System.err.println("Erreur fermeture pour client " + clientId + ": " + e.getMessage());
            }
        }
    }
}