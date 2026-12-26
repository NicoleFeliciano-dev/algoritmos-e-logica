package codeforces.l1000;
import java.util.Scanner;

public class B2256 {
    static int maneiras = 0;
    static boolean invalido;

    static String string;
    static int tamanho;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        for (int i = 0; i < n; i++) {
            tamanho = input.nextInt();
            input.nextLine();

            invalido = false;
            string = input.nextLine();

            String concatenacaoInicial = string.substring(0,2);
            switch (concatenacaoInicial) {
                case "11":
                    maneiras = 1;
                    encontrarCaminhos('0',0);
                    break;
                case "00":
                    maneiras = 1;
                    encontrarCaminhos('1',0);
                    break;
                case "01":
                    maneiras = 1;
                    encontrarCaminhos('1',1);
                    break;
                case "10":
                    maneiras = 1;
                    encontrarCaminhos('0',1);
                    break;
                case "??":
                    maneiras = 4;
                    for (int m = 0; m < 2; m++) {
                        for (int p = 0; p < 2; p++) {
                            String valor = m+"";
                            encontrarCaminhos(valor.charAt(0),p);
                        }
                    }
                    break;
                case "0?":
                    maneiras = 2;
                    for (int p = 0; p < 2; p++) {
                        boolean valor = (p == 0);
                        int r = (valor?0:1);
                        encontrarCaminhos('1',r);
                    }
                    break;
                case "?0":
                    maneiras = 2;
                    for (int p = 0; p < 2; p++) {
                        boolean valor = (p == 0);
                        String c = (valor?1:0)+"";
                        int r = (valor?0:1);
                        encontrarCaminhos(c.charAt(0),r);
                    }
                    break;
                case "1?":
                    maneiras = 2;
                    for (int p = 0; p < 2; p++) {
                        boolean valor = (p == 1);
                        int r = (valor?0:1);
                        encontrarCaminhos('0',r);
                    }
                    break;
                case "?1":
                    maneiras = 2;
                    for (int p = 0; p < 2; p++) {
                        boolean valor = (p == 1);
                        String c = (valor?0:1)+"";
                        int r = (valor?0:1);
                        encontrarCaminhos(c.charAt(0),r);
                    }
                    break;
            }

            System.out.println(maneiras);
        }
    }

    static void encontrarCaminhos(char proximoValor, int repeticoes){
        for (int j = 2; j < tamanho; j++) {
            if (string.charAt(j) == proximoValor || string.charAt(j) == '?') {
                if (repeticoes > 0){
                    boolean valor = (proximoValor == '0');
                    String c = (valor?1:0)+"";

                    proximoValor = c.charAt(0);
                    repeticoes = 0;
                }else{
                    repeticoes++;
                }
            }else{
                maneiras --;
                break;
            }
        }
    }
}
