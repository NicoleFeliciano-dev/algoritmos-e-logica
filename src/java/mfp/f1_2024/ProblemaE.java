package java.mfp.f1_2024;

import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class ProblemaE {
    static int idSede1;
    static int idSede2;

    static int distanciaMaxima;
    static int quantidadeSedes;

    static int[][] coordenadasSede;
    static ArrayList[] caminhos;

    static Map<Point, Integer> sedesCoordenadas = new HashMap<>();
    static int[] componentes;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        quantidadeSedes = Integer.parseInt(st.nextToken());

        int quantidadePerguntas = Integer.parseInt(st.nextToken());
        distanciaMaxima = Integer.parseInt(st.nextToken());

        coordenadasSede = new int[quantidadeSedes][2];
        caminhos = new ArrayList[quantidadeSedes];

        for(int i = 0; i < quantidadeSedes; i++){
            st = new StringTokenizer(br.readLine());

            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            coordenadasSede[i][0] = x;
            coordenadasSede[i][1] = y;

            Point p = new Point(x, y);
            sedesCoordenadas.put(p, i);

            caminhos[i] = new ArrayList<>();
        }

        componentes = new int[quantidadeSedes];
        Arrays.fill(componentes, -1);

        int componenteAtual = 1;

        for (int i = 0; i < quantidadeSedes; i++) {
            if (componentes[i] == -1) {
                separarComponentes(i, componenteAtual);
                componenteAtual++;
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < quantidadePerguntas; i++){
            st = new StringTokenizer(br.readLine());

            idSede1 = Integer.parseInt(st.nextToken()) - 1;
            idSede2 = Integer.parseInt(st.nextToken()) - 1;

            if (componentes[idSede1] == componentes[idSede2]) {
                sb.append("S\n");
            } else {
                sb.append("N\n");
            }
        }

        System.out.print(sb);
    }

    static void separarComponentes(int inicio, int componenteAtual) {
        ArrayDeque<Integer> pilha = new ArrayDeque<>();
        pilha.push(inicio);

        while (!pilha.isEmpty()) {
            int atual = pilha.pop();

            if (componentes[atual] != -1)
                continue;

            componentes[atual] = componenteAtual;

            int x = coordenadasSede[atual][0];
            int y = coordenadasSede[atual][1];

            for (int dx = -distanciaMaxima; dx <= distanciaMaxima; dx++) {
                for (int dy = -distanciaMaxima; dy <= distanciaMaxima; dy++) {

                    if (dx * dx + dy * dy > distanciaMaxima * distanciaMaxima)
                        continue;

                    Integer vizinho = sedesCoordenadas.get(new Point(x + dx, y + dy));

                    if (vizinho != null && componentes[vizinho] == -1) {
                        pilha.push(vizinho);
                    }
                }
            }
        }
    }
}