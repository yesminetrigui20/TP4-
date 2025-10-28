package udpclient;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ClientUDP {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress serveurAdresse = InetAddress.getByName("localhost");
            
            int serveurPort = 1234;

            Scanner sc = new Scanner(System.in);
            System.out.print("Entrez votre nom d'utilisateur : ");
            String username = sc.nextLine();

            while (true) {
                System.out.print("Votre message : ");
                String message = sc.nextLine();

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Déconnexion");
                    break;
                }

                String msgFinal = "[" + username + "] : " + message;
                byte[] data = msgFinal.getBytes();

                DatagramPacket packet = new DatagramPacket(data, data.length, serveurAdresse, serveurPort);
                socket.send(packet);
            }

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
