package java.codeforces.l800;

import java.util.Scanner;

public class A236 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String username  = input.next();

        StringBuilder letrasPassadas = new StringBuilder();
        int distintos = 0;

        for (int i = 0; i < username.length(); i++) {
            char c = username.charAt(i);

            if (!letrasPassadas.toString().contains(String.valueOf(c))) {
                letrasPassadas.append(c);
                distintos++;
            }
        }

        if (distintos % 2 == 0){
            System.out.println("CHAT WITH HER!");
        }else {
            System.out.println("IGNORE HIM!");
        }
    }
}
