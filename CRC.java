
import java.util.Scanner;

public class CRC {
    static String gp = "10001000000100001";

    static String divide(String data) {
        char[] bits = data.toCharArray();

        for (int i = 0; i <= bits.length - 17; i++) {
            if (bits[i] == '1') {
                for (int j = 0; j < 17; j++)
                    bits[i + j] = (bits[i + j] == gp.charAt(j)) ? '0' : '1';
            }
        }

        return new String(bits, bits.length - 16, 16);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter data bits: ");
        String data = sc.next();

        String crc = divide(data + "0000000000000000");
        String code = data + crc;

        System.out.println("CRC: " + code);

        System.out.print("Enter received data bits: ");
        String received = sc.next();

        String rem = divide(received);

        if (rem.equals("0000000000000000"))
            System.out.println("Correct Data");
        else
            System.out.println("Invalid Data");

        sc.close();
    }
}
