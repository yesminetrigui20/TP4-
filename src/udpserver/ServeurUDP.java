package udpserver;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;

public class ServeurUDP {
    public static void main(String[] args) {
        try {
            // Création du socket UDP sur le port 1234
            DatagramSocket socket = new DatagramSocket(null);
            socket.bind(new InetSocketAddress(1234));
            System.out.println("Serveur UDP en attente sur le port 1234");

            byte[] buffer = new byte[1024];
            
            
            
            while (true) {
                // Réception du message
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                String message = new String(packet.getData(), 0, packet.getLength());
                System.out.println("Message reçu de " +
                        packet.getAddress().getHostAddress() + ":" +
                        packet.getPort() + " → " + message);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}