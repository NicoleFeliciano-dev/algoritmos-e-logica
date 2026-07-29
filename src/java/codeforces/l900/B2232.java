package java.codeforces.l900;

import java.util.Scanner;

public class B2232 {
    static int posicoes;
    static long[] alturas;
    static long menorValor;
    static long soma;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();

        for (int i = 0; i < t; i++) {
            posicoes = input.nextInt();
            alturas = new long[posicoes];

            soma = 0;

            for (int j = 0; j < posicoes; j++) {
                alturas[j] = input.nextLong();
            }

            menorValor = alturas[0];

            for (int j = 0; j < posicoes; j++) {
                testarCasos(j);
            }

            System.out.println();
        }
    }

    static void testarCasos(int posAtual){
        soma += alturas[posAtual];

        long alturaAtual = (soma) / (posAtual + 1);
        menorValor = Math.min(menorValor, alturaAtual);

        System.out.print(menorValor+" ");
    }
}
