package java.codeforces.l900;

import java.util.Scanner;

public class A2216 {
    static int[] quantidadeAtual;
    static int[] limitePorCurso;
    static int[] interesseInicial;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int casos  = input.nextInt();

        for(int c = 0; c < casos; c++){
            int cursos = input.nextInt();
            int niveisPrioridade = input.nextInt();

            int limiteMaximo = niveisPrioridade + 1;

            limitePorCurso = new int[niveisPrioridade+1]; //Limite de cursos em cada nivel
            for(int i = 0; i < niveisPrioridade; i++){
                limitePorCurso[i] = input.nextInt();
            }

            quantidadeAtual = new int[niveisPrioridade+1]; //Pega a quantidade de cursos que estão em nivel específico

            interesseInicial = new int[cursos]; //Nivel inicial
            for(int i = 0; i < cursos; i++){
                interesseInicial[i] = input.nextInt();
            }

            atualizarLimitePorCurso();

            int nivelAtual = acharMenorNivelDisponivel(1);
            boolean matrizCompleta = false;

            int modificacoes = 0;
            StringBuilder valoresModificados = new StringBuilder();


            while (!matrizCompleta){

                for(int i = 0; i < cursos; i++){
                    int nivelAtualDoCurso = interesseInicial[i];

                    if (nivelAtualDoCurso == nivelAtual){
                        if (quantidadeAtual[nivelAtualDoCurso] < limitePorCurso[nivelAtualDoCurso] || nivelAtualDoCurso+1 == limiteMaximo){
                            valoresModificados.append((i + 1)).append(" ");
                            modificacoes++;

                            interesseInicial[i] += 1;
                            quantidadeAtual[nivelAtualDoCurso-1] -= 1;
                            quantidadeAtual[nivelAtualDoCurso] += 1;
                        }
                    }
                }

                nivelAtual = acharMenorNivelDisponivel(nivelAtual);
                matrizCompleta = true;

                for (int j : interesseInicial) {
                    if (j < limiteMaximo) {
                        matrizCompleta = false;
                        break;
                    }
                }

                if (modificacoes >= 1000){
                    matrizCompleta = true;
                }
            }

            if (modificacoes <= 1000) {
                System.out.println(modificacoes);
                System.out.println(valoresModificados);
            }else {
                System.out.println(-1);
            }
        }
    }

    static int acharMenorNivelDisponivel(int nivelDisponivel){
        nivelDisponivel++;

        if (nivelDisponivel > limitePorCurso.length-1){
            nivelDisponivel = 1;
        }

        return nivelDisponivel;
    }

    static void atualizarLimitePorCurso(){
        for(int i = 0; i < limitePorCurso.length; i++){
            int quantAtual = 0;

            for (int k : interesseInicial) {
                if (k == i + 1) {
                    quantAtual++;
                }
            }
            quantidadeAtual[i] = quantAtual;
        }
    }
}
