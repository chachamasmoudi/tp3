package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        int port = 1234;
        int clientIdCounter = 1;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur en écoute sur le port " + port);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                new ClientThread(clientSocket, clientIdCounter++).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}