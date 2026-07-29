package java.codeforces.l800;

import java.util.Scanner;

public class A112 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String valor1 = input.next().toLowerCase();
        String valor2 = input.next().toLowerCase();

        int ordem = valor1.compareTo(valor2);
        System.out.println(Integer.signum(ordem));
    }
}
