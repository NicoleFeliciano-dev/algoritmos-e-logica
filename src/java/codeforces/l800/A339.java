package java.codeforces.l800;

import java.util.Arrays;
import java.util.Scanner;

public class A339 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String equacao = input.next();

        String sinal = "\\+";
        String[] parcelas = equacao.split(sinal);

        Arrays.sort(parcelas);
        StringBuilder resultado = new StringBuilder();

        for(int i = 0; i < parcelas.length; i++){
            String p = "";
            String valor = parcelas[i];

            if (i < parcelas.length-1){
                p = "+";
            }

            resultado.append(valor).append(p);
        }

        System.out.println(resultado);
    }
}
