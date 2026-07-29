package java.codeforces.l800;

import java.util.Scanner;

public class A71 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        final int LIMITE = 10;

        for (int i = 0; i < n; i++){
            String palavra = input.next();
            String palavraAbreviada;

            int tamanho = palavra.length();

            if (tamanho > LIMITE) {
                palavraAbreviada = palavra.charAt(0) + String.valueOf(tamanho-2) + palavra.charAt(tamanho-1);
            }else{
                palavraAbreviada = palavra;
            }

            System.out.println(palavraAbreviada);
        }
    }
}
