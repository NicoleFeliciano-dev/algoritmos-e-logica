package java.codeforces.l900;

import java.util.Scanner;

public class B2238 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        for (int i = 0; i < n; i++) {
            int quantOlhos = input.nextInt();
            long quantidade = 0;

            for (int q = 1; q <= quantOlhos; q++){
                long divisor = quantOlhos/q;
                quantidade += (long) Math.pow(divisor,2);
            }

            System.out.println(quantidade);
        }
    }
}
