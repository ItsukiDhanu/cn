import java.net.*;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket client = new DatagramSocket(9877);
        byte[] data = new byte[1024];

        while (true) {
            DatagramPacket packet = new DatagramPacket(data, data.length);
            client.receive(packet);

            String msg = new String(packet.getData(), 0, packet.getLength());

            System.out.println("Server: " + msg);
        }
    }
}