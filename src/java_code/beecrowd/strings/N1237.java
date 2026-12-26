package java.beecrowd.strings;

import java.util.Scanner;

public class N1237 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (input.hasNextLine()) {
            String valor1 = input.nextLine();
            String valor2 = input.nextLine();

            int maiorCombinacao = 0;
            int index = 1;

            for (int i = 0; i < valor1.length(); i++) {//Aumento o index a cada ciclo
                for (int v1 = 0; v1 < valor1.length(); v1++) {
                    int limite = v1 + index;

                    if (limite > valor1.length()) {
                        break;
                    }


                    String p1 = valor1.substring(v1,limite);

                    if (valor2.contains(p1) && maiorCombinacao < p1.length()) {
                        maiorCombinacao = p1.length();
                    }
                }

                if (index < valor1.length()){
                    index++;
                }

            }

            System.out.println(maiorCombinacao);
        }
    }
}
