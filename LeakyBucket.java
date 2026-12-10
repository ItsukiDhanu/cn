import java.util.Scanner;

public class LeakyBucket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int capacity = 4, rate = 3, rem = 0;

        System.out.print("Enter number of packets: ");
        int n = sc.nextInt();

        System.out.println("Enter packet sizes:");

        System.out.println("\nClock\tPacket\tStatus\t\tSent\tRemaining");

        for (int i = 1; i <= n; i++) {
            int packet = sc.nextInt();

            if (rem + packet > capacity)
                System.out.print(i + "\t" + packet + "\tDropped");
            else {
                rem += packet;
                System.out.print(i + "\t" + packet + "\tAccepted");
            }

            int sent = Math.min(rem, rate);
            rem -= sent;

            System.out.println("\t" + sent + "\t" + rem);
        }

        sc.close();
    }
}
