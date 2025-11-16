package chatudp;
import java.net.*;
public class UDPServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(1234);
        byte[] buffer = new byte[1024];
        System.out.println("Server started, waiting for messages...");
        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);
            String message = new String(packet.getData(), 0, packet.getLength());
            System.out.println("Received from " + packet.getAddress() + ":" + packet.getPort() + " - " + message);
        }
    }
}