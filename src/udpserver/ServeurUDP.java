package udpserver;

import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

public class ServeurUDP {
    public static void main(String[] args) {
        final int PORT = 1234;
        final int BUFFER_SIZE = 1024;

        // Liste pour enregistrer les adresses des clients connectés
        Set<SocketAddress> clients = new HashSet<>();

        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println(" Serveur UDP en attente sur le port " + PORT );

            while (true) {
                //  Réception du message 
                byte[] buffer = new byte[BUFFER_SIZE];
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                // Conversion des données reçues en texte
                String message = new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8);

                // Adresse de l'expéditeur
                SocketAddress senderAddr = packet.getSocketAddress();

                // --- Ajout du client s’il n’est pas déjà enregistré ---
                if (clients.add(senderAddr)) {
                    System.out.println("➕ Nouveau client ajouté : " + senderAddr);
                }

                System.out.println("Message reçu de " + senderAddr + " : " + message);

                //  Diffusion du message à tous les autres clients 
                for (SocketAddress clientAddr : clients) {
                    if (!clientAddr.equals(senderAddr)) { 
                        byte[] dataToSend = message.getBytes(StandardCharsets.UTF_8);
                        DatagramPacket sendPacket = new DatagramPacket(dataToSend, dataToSend.length, clientAddr);
                        socket.send(sendPacket);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
