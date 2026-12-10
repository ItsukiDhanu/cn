import java.net.*;
import java.util.Scanner;

public class UDPServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket server = new DatagramSocket(9876);
        Scanner sc = new Scanner(System.in);

        InetAddress ip = InetAddress.getByName("localhost");

        while (true) {
            System.out.print("Enter message: ");
            String msg = sc.nextLine();

            byte[] data = msg.getBytes();

            DatagramPacket packet =
                new DatagramPacket(data, data.length, ip, 9877);

            server.send(packet);
        }
    }
}