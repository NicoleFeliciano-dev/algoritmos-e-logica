package java.codeforces.l800;

import java.util.Scanner;

public class A50 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int m = input.nextInt();
        int n = input.nextInt();

        int tamanho = m*n;
        int resto = tamanho % 2;

        System.out.println((tamanho-resto)/2);
    }
}
