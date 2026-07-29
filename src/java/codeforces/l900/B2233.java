package java.codeforces.l900;

import java.util.Scanner;

public class B2233 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int testes = input.nextInt();

        for (int i = 0; i < testes; i++){
            int limite = input.nextInt();
            int[] array = new int[limite*4];

            int[] novoRamo = new int[limite];
            int novoValor = limite;

            for (int k = 0; k < limite; k++){
                novoRamo[k] = novoValor;
                novoValor--;
            }

            if (limite % 2 != 0 && limite > 1){
                int meio = limite / 2;
                int aux = novoRamo[meio];

                novoRamo[meio] = novoRamo[meio+1];
                novoRamo[meio+1] = aux;
            }

            for (int j = 0; j < 4; j++){
                if (j != 2){
                    for (int k = 1; k <= limite; k++){
                        array[(k+j*limite)-1] = k;
                    }
                }else {
                    for (int k = 1; k <= novoRamo.length; k++){
                        int novoIndex = (k+j*limite)-1;
                        array[novoIndex] = novoRamo[k-1];
                    }
                }
            }

            for (int k = 1; k <= array.length; k++){
                System.out.print(array[k-1]+" ");
            }
            System.out.println();
        }
    }
}
