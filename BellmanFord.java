import java.util.Scanner;

public class BellmanFord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();

        int[][] a = new int[n][n];
        int[] d = new int[n];

        System.out.println("Enter adjacency matrix:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();

                if (i != j && a[i][j] == 0)
                    a[i][j] = 999;
            }

        System.out.print("Enter source vertex: ");
        int s = sc.nextInt();

        for (int i = 0; i < n; i++)
            d[i] = 999;

        d[s] = 0;

        for (int k = 1; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (d[i] != 999 && d[i] + a[i][j] < d[j])
                        d[j] = d[i] + a[i][j];

        for (int i = 0; i < n; i++)
            System.out.println("Distance from " + s + " to " + i + " = " +
                    (d[i] == 999 ? "Unreachable" : d[i]));

        sc.close();
    }
}
