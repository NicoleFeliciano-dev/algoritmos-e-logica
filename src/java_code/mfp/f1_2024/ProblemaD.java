package java.mfp.f1_2024;

import java.util.ArrayList;
import java.util.Scanner;

//obs: O código está obsoleto e apresenta problemas de otimização. Não é aceito na submissão de código!

public class ProblemaD {
    static ArrayList<Integer>[] filhos;
    static int[] pais;

    static boolean[] selecionados;
    static int[] heranca;
    static int maiorValor;

    static int numHerdeiros;
    static int numFamiliares;

    static boolean[] invalidos;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        numFamiliares = input.nextInt();
        numHerdeiros = input.nextInt();

        invalidos = new boolean[numFamiliares];
        heranca = new int[numFamiliares];
        filhos = new ArrayList[numFamiliares];
        pais = new int[numFamiliares];
        selecionados = new boolean[numFamiliares];

        for (int i = 0; i < numFamiliares; i++) {
            filhos[i] = new ArrayList<>();
        }

        for (int i = 1; i < numFamiliares; i++) {
            heranca[i] = input.nextInt();
        }

        for (int i = 1; i < numFamiliares; i++) { // Adiciona todos os filhos do pai
            int pai = input.nextInt()-1;
            pais[i] = pai;
            filhos[pai].add(i);
        }

        buscarMaiorValor(1,0,0);
        System.out.println(maiorValor);
    }

    public static void buscarMaiorValor(int familiarAtualID, int soma, int quant){
        if (quant == numHerdeiros){
            maiorValor = Math.max(maiorValor,soma);
            return;
        }

        if (familiarAtualID >= numFamiliares){
            return; //Finalizar a busca total
        }

        buscarMaiorValor(familiarAtualID+1,soma,quant);

        if (!invalidos[familiarAtualID]){
            selecionados[familiarAtualID] = true;

            ArrayList<Integer> bloqueadosAgora = bloquearHerdeiros(familiarAtualID);
            buscarMaiorValor(familiarAtualID+1,soma+heranca[familiarAtualID],quant+1);

            selecionados[familiarAtualID] = false;
            for (int i : bloqueadosAgora) {
                invalidos[i] = false; //Desfaz as modificações, mas não todas,
            }
        }
    }

    //Bloqueia Herdeiros de um mesmo ramo
    public static ArrayList<Integer> bloquearHerdeiros(int familiarAtualID){
        invalidos[familiarAtualID] = true;

        ArrayList<Integer> bloqueados = new ArrayList<>();//Pega as modificações atuais de cada id
        bloquerFilhos(familiarAtualID,bloqueados);

        bloqueados.add(familiarAtualID);
        int parenteAtual = familiarAtualID;

        while (parenteAtual != 0){ //Adiciona todos os ancestrais diretos
            parenteAtual = pais[parenteAtual];

            if (!invalidos[parenteAtual]) {
                invalidos[parenteAtual] = true;
                bloqueados.add(parenteAtual);
            }
        }

        return bloqueados;
    }

    static void bloquerFilhos(int idAtual,ArrayList<Integer> bloqueados){
        ArrayList <Integer> filhosAtuais = filhos[idAtual];

        if (!invalidos[idAtual]){
            invalidos[idAtual] = true;
            bloqueados.add(idAtual);
        }

        if (!filhosAtuais.isEmpty()){
            for (int filho : filhosAtuais){
                bloquerFilhos(filho,bloqueados);
            }
        }
    }
}