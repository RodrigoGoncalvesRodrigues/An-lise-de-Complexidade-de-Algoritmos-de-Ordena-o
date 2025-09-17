package Aula09.Exercicio;

import java.util.Random;

public class Complexidade {
    private static int comparacoesMerge = 0;
    private static int trocasMerge = 0;
    private static int comparacoesQuick = 0;
    private  static int trocasQuick = 0;



    public static void bubbleSort(int[] vetor) {
        int n = vetor.length;
        int comparacoes = 0;//pode ser comparações
        int trocas = 0;
        double tempoInicial = System.nanoTime();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                comparacoes++;
                if (vetor[j] > vetor[j + 1]) {
                    trocas++;
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                }

            }
        }
        double tempoFinal = System.nanoTime();
        double tempo = tempoFinal - tempoInicial;
        double tempoSegundos = tempo / 1_000_000_000;
        System.out.println("Bubble Sort: ");
        System.out.println("Número de comparações: " + comparacoes);
        System.out.println("Número de trocas: " + trocas);
        System.out.println("Tempo gasto em segundos: " + tempoSegundos + "\n");
    }

    public static void selectionSort(int[] vetor) {
        int n = vetor.length;
        int comparacoes = 0;
        int trocas = 0;
        double tempoInicial = System.nanoTime();
        for (int i = 0; i < n - 1; i++) {
            int indiceMinimo = i;
            for (int j = i + 1; j < n; j++) {
                comparacoes++;
                if (vetor[j] < vetor[indiceMinimo]) {
                    indiceMinimo = j;
                }

            }
            if(indiceMinimo != i){
            trocas++;
            int aux = vetor[indiceMinimo];
            vetor[indiceMinimo] = vetor[i];
            vetor[i] = aux;
            }

        }
        double tempoFinal = System.nanoTime();
        double tempo = tempoFinal - tempoInicial;
        double tempoSegundos = tempo / 1_000_000_000;
        System.out.println("Selection Sort: ");
        System.out.println("Número de comparações: " + comparacoes);
        System.out.println("Número de trocas: " + trocas);
        System.out.println("Tempo gasto em segundos: " + tempoSegundos +"\n");
    }

    public static void insertionSort(int[] vetor) {
        int n = vetor.length;
        int comparacoes = 0;
        int trocas = 0;
        double tempoInicial = System.nanoTime();
        for (int i = 1; i < n; i++) {
            int valor = vetor[i];
            int j = i - 1;
            comparacoes++;
            while (j >= 0 && vetor[j] > valor) {
                comparacoes++;
                vetor[j + 1] = vetor[j];
                j--;

            }
            trocas++;
            vetor[j + 1] = valor;
        }
        double tempoFinal = System.nanoTime();
        double tempo = tempoFinal - tempoInicial;
        double tempoSegundos = tempo / 1_000_000_000;
        System.out.println("Insertion Sort: ");
        System.out.println("Número de comparações: " + comparacoes);
        System.out.println("Número de trocas: " + trocas);
        System.out.println("Tempo gasto em segundos: " + tempoSegundos +"\n");
    }

    public static void executarMergeSort(int[] vetor) {
        comparacoesMerge = 0;
        trocasMerge = 0;
        double tempoInicial = System.nanoTime();
        mergeSort(vetor,0,vetor.length-1);
        double tempoFinal = System.nanoTime();
        double tempo = tempoFinal - tempoInicial;
        double tempoSegundos = tempo / 1_000_000_000;
        System.out.println("Merge Sort: ");
        System.out.println("Número de comparações: " + comparacoesMerge);
        System.out.println("Número de trocas: " + trocasMerge);
        System.out.println("Tempo gasto em segundos: " + tempoSegundos +"\n");


    }
    public static void mergeSort(int[] vetor, int inicio, int fim) {
        if (inicio < fim) {
            int meio = (inicio + fim) / 2;
            mergeSort(vetor, inicio, meio);
            mergeSort(vetor, meio + 1, fim);
            merge(vetor, inicio, meio, fim);
        }

    }
    private static void merge(int[] vetor, int inicio, int meio, int fim) {
        // Passo 1: Determinar os tamanhos dos dois subarrays
        int n1 = meio - inicio + 1;
        int n2 = fim - meio;

        // Passo 2: Criar arrays temporários para armazenar os subarrays
        int[] esquerda = new int[n1];
        int[] direita = new int[n2];

        // Passo 3: Copiar os dados para os arrays temporários
        for (int i = 0; i < n1; i++)
            esquerda[i] = vetor[inicio + i];

        for (int j = 0; j < n2; j++)
            direita[j] = vetor[meio + 1 + j];

        // Passo 4: Mesclar os arrays temporários de volta no array original
        int i = 0, j = 0;
        int k = inicio;
        while (i < n1 && j < n2) {
            comparacoesMerge++;
            if (esquerda[i] <= direita[j]) {

                vetor[k] = esquerda[i];
                trocasMerge++;
                i++;
            } else {

                vetor[k] = direita[j];
                trocasMerge++;
                j++;
            }
            k++;
        }
        // Passo 5: Copiar os elementos restantes de esquerda[], se houver
        while (i < n1) {
            vetor[k] = esquerda[i];
            trocasMerge++;
            i++;
            k++;
        }

        // Passo 6: Copiar os elementos restantes de direita[], se houver
        while (j < n2) {
            vetor[k] = direita[j];
            trocasMerge++;
            j++;
            k++;
        }
    }

    public static void executarQuickSort(int[]vetor){
        comparacoesQuick = 0;
        trocasQuick = 0;
        double tempoInicial = System.nanoTime();
        quickSort(vetor,0,vetor.length -1);
        double tempoFinal = System.nanoTime();
        double tempo = tempoFinal - tempoInicial;
        double tempoSegundos = tempo / 1_000_000_000;
        System.out.println("Quick Sort: ");
        System.out.println("Número de comparações: " + comparacoesQuick);
        System.out.println("Número de trocas: " + trocasQuick);
        System.out.println("Tempo gasto em segundos: " + tempoSegundos +"\n");
    }

    public static void quickSort(int[] vetor, int inicio, int fim) {
        if (inicio < fim) {
            // Particiona o vetor e retorna o índice do pivô
            int indicePivo = particionar(vetor, inicio, fim);
            // Ordena a sublista à esquerda do pivô
            quickSort(vetor, inicio, indicePivo - 1);

            //Ordena a sublista à direita do pivô
            quickSort(vetor, indicePivo + 1, fim);

        }


    }

    private static int particionar(int[] vetor, int inicio, int fim) {
        int pivoIndex = inicio + new Random().nextInt(fim - inicio + 1);
        int temp2 = vetor[pivoIndex];
        vetor[pivoIndex] = vetor[fim];
        vetor[fim] = temp2;
        int pivo = vetor[fim]; // Escolhe o último elemento como pivô
        int i = (inicio - 1); // Índice do menor elemento

        for (int j = inicio; j < fim; j++) {
            comparacoesQuick++;
            if (vetor[j] <= pivo) { // Se o elemento atual é menor ou igual ao pivô
                trocasQuick ++;
                i++;
                // Troca vetor[i] e vetor[j]
                int temp = vetor[i];
                vetor[i] = vetor[j];
                vetor[j] = temp;
            }
        }
        // Troca vetor[i+1] com o pivô (vetor[fim])
        trocasQuick ++;
        int temp = vetor[i + 1];
        vetor[i + 1] = vetor[fim];
        vetor[fim] = temp;

        return i + 1; // Retorna o índice do pivô
    }

}
