package java.mfp.f1_2024;

import java.util.Scanner;

public class ProblemaF {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int vitorias = input.nextInt();

        int programacao = 8;
        int volei = 4;
        int futebol = 2;
        int corrida = 1;

        int modalidadesPorVitoria = 0;

        while (vitorias > 0){
            if (vitorias >= programacao){
                vitorias -= programacao;
                modalidadesPorVitoria++;

            } else if (vitorias >= volei) {
                vitorias -= volei;
                modalidadesPorVitoria++;

            } else if (vitorias >= futebol) {
                vitorias -= futebol;
                modalidadesPorVitoria++;

            } else{
                vitorias -= corrida;
                modalidadesPorVitoria++;
            }
        }

        System.out.println(modalidadesPorVitoria);
    }
}
