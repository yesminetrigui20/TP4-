package udpclient;

import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClientUDP {

    public static void main(String[] args) {
        final int SERVER_PORT = 1234;
        final String SERVER_HOST = "localhost";

        try {
            InetAddress serveurAdresse = InetAddress.getByName(SERVER_HOST);
            DatagramSocket socket = new DatagramSocket();

            Scanner sc = new Scanner(System.in);
            System.out.print("Entrez votre nom d'utilisateur : ");
            String username = sc.nextLine();

            System.out.println("Connecté au serveur UDP (" + SERVER_HOST + ":" + SERVER_PORT + ")");
            System.out.println("Tapez vos messages ");

            Thread receptionThread = new Thread(() -> {
                byte[] buffer = new byte[1024];
                while (true) {
                    try {
                        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                        socket.receive(packet);

                        String message = new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8);
                        System.out.println("\n Nouveau message : " + message);
                        System.out.print("Votre message : ");
                    } catch (Exception e) {
                        break; 
                    }
                }
            });
            receptionThread.start();

           
            while (true) {
                System.out.print("Votre message : ");
                String message = sc.nextLine();

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Déconnexion du chat...");
                    socket.close();
                    break;
                }

                String msgFinal = "[" + username + "] : " + message;
                byte[] data = msgFinal.getBytes(StandardCharsets.UTF_8);

                DatagramPacket packet = new DatagramPacket(data, data.length, serveurAdresse, SERVER_PORT);
                socket.send(packet);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
