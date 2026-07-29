package java.codeforces.l800;

import java.util.Scanner;

public class A263 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int x = 0;
        int y = 0;

        for (int i = 1; i <= 5; i++){
            for (int j = 1; j <= 5; j++){
                int valor = input.nextInt();

                if (valor == 1) {
                    y = i;
                    x = j;
                }
            }
        }

        int distancia = Math.abs(3 - x) + Math.abs(3 - y);
        System.out.println(distancia);
    }
}
