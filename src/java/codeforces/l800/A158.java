package java.codeforces.l800;

import java.util.Scanner;

public class A158 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numParticipantes = input.nextInt();
        int ultimoLugar = input.nextInt();

        int pontuacaoMinima = 0;
        int classificados = 0;

        for (int i = 0; i < numParticipantes; i++) {
            int pontuacao =  input.nextInt();

            if (i == ultimoLugar-1){
                pontuacaoMinima = pontuacao;
            }

            if (pontuacao >= pontuacaoMinima && pontuacao > 0) {
                classificados++;
            }
        }

        System.out.println(classificados);
    }
}
