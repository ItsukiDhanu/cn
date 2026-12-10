import java.net.*;
import java.io.*;

public class TCPClient {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("127.0.0.1", 4000);

        BufferedReader key = new BufferedReader(
            new InputStreamReader(System.in));

        System.out.print("Enter file name: ");
        String fname = key.readLine();

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        out.println(fname);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));

        String str = in.readLine();

        if (str == null) {
            System.out.println("File not found");
        } else {
            System.out.println("File contents:");

            do {
                System.out.println(str);
                str = in.readLine();
            } while (str != null);
        }

        socket.close();
    }
}