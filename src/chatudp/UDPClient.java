package chatudp;
import java.net.*;
import java.util.Scanner;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez votre nom d'utilisateur: ");
        String username = scanner.nextLine();

        DatagramSocket socket = new DatagramSocket();
        InetAddress serverAddress = InetAddress.getByName("localhost"); 
        int port = 1234;

        while (true) {
            System.out.print("Message: ");
            String message = scanner.nextLine();
            String msgToSend = username + " " + message;
            byte[] buffer = msgToSend.getBytes();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, serverAddress, port);
            socket.send(packet);
        }
    }
}