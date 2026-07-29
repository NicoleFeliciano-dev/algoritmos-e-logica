package java.codeforces.l800;

import java.util.Scanner;

public class A231 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int problemas = input.nextInt();
        int problemasResolvidos = 0;

        for(int i = 0; i < problemas; i++){
            int pessoasQueSabem = 0;

            for (int p = 0; p < 3; p++){
                pessoasQueSabem += input.nextInt();
            }

            if (pessoasQueSabem >= 2){
                problemasResolvidos++;
            }
        }

        System.out.println(problemasResolvidos);
    }
}
