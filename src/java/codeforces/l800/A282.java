package java.codeforces.l800;

import java.util.Scanner;

public class A282 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        input.nextLine();
        int x = 0;

        for (int i = 0; i < n; i++) {
            String comando = input.next();
            if (comando.contains("+")){
                x++;
            }else{
                x--;
            }
        }

        System.out.println(x);
    }
}
