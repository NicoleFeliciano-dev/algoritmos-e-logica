package java.codeforces.l800;

/*
* L800 - 4A. Watermelon
*
* Algoritmos:
* - Brute Force
*
* Complexidade:
* Tempo: 1s
* Memória: 64mb
*/

import java.util.Scanner;

public class A4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int kilos = input.nextInt();

        if (kilos > 2){
            if (kilos % 2 == 0){
                System.out.println("YES");
            }else {
                System.out.println("NO");
            }
        }else  {
            System.out.println("NO");
        }
    }
}
