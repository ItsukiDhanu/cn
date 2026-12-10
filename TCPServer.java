import java.net.*;
import java.io.*;

public class TCPServer {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(4000);

        while (true) {
            System.out.println("Server waiting for connection...");
            Socket socket = server.accept();

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            String fname = in.readLine();
            System.out.println("Requested file: " + fname);

            try {
                BufferedReader file = new BufferedReader(new FileReader(fname));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                String str;
                while ((str = file.readLine()) != null)
                    out.println(str);

                System.out.println("File sent successfully");
                file.close();
                out.close();

            } catch (FileNotFoundException e) {
                System.out.println("File not found");
            }

            socket.close();
        }
    }
}