package operation;

import java.io.Serializable;

public class Operation implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int operand1;
    private String operateur;
    private int operand2;
    private double resultat;
    private String status; // "SUCCESS", "ERROR", ou "INFO"
    private String messageErreur;
    private int clientId;
    
    // Constructeur pour opérations
    public Operation(int operand1, String operateur, int operand2) {
        this.operand1 = operand1;
        this.operateur = operateur;
        this.operand2 = operand2;
        this.status = "PENDING";
        this.clientId = -1;
    }
    
    // Constructeur pour messages info
    public Operation(String message, int clientId) {
        this.status = "INFO";
        this.messageErreur = message;
        this.clientId = clientId;
    }
    
    // Getters
    public int getOperand1() { return operand1; }
    public String getOperateur() { return operateur; }
    public int getOperand2() { return operand2; }
    public double getResultat() { return resultat; }
    public String getStatus() { return status; }
    public String getMessageErreur() { return messageErreur; }
    public int getClientId() { return clientId; }
    
    // Setters
    public void setOperand1(int operand1) { this.operand1 = operand1; }
    public void setOperateur(String operateur) { this.operateur = operateur; }
    public void setOperand2(int operand2) { this.operand2 = operand2; }
    public void setResultat(double resultat) { this.resultat = resultat; this.status = "SUCCESS"; }
    public void setMessageErreur(String messageErreur) { this.messageErreur = messageErreur; this.status = "ERROR"; }
    public void setClientId(int clientId) { this.clientId = clientId; }
    
    @Override
    public String toString() {
        if ("SUCCESS".equals(status)) {
            return "Client " + clientId + ": " + operand1 + " " + operateur + " " + operand2 + " = " + resultat;
        } else if ("ERROR".equals(status)) {
            return "Client " + clientId + ": ERREUR: " + messageErreur;
        } else if ("INFO".equals(status)) {
            return messageErreur;
        } else {
            return "Client " + clientId + ": " + operand1 + " " + operateur + " " + operand2;
        }
    }
}