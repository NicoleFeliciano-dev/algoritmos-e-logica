package java.mfp.f1_2024;

import java.util.Scanner;

public class ProblemaG {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int anotacoes = input.nextInt();

        input.nextLine();
        int[] times = new int[2];

        for (int i = 0; i < anotacoes; i++) {
            String valorNaoFormatado = input.nextLine();

            String[] valores = valorNaoFormatado.split(" ");

            int timeAtual = Integer.parseInt(valores[1].trim());
            int pontoAtual = Integer.parseInt(valores[2].replace("+","").trim());

            times[timeAtual-1] += pontoAtual;
        }

        System.out.println(times[0] + " x " + times[1]);
    }
}
