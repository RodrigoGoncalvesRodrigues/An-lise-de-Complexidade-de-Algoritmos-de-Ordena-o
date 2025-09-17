package Aula09.Exercicio;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] vetorCemMil = new int[100000];

//        Random r = new Random();
//        for(int i =0 ; i < vetor.length; i++){
//            vetor[i]  = r.nextInt(100);
//        }
//        int j = 0;
//        for(int i = vetorCemMil.length ;  i > 0; i--){
//            vetorCemMil[j]  = i;
//            j++;
//        }
//
////        Inversos (Ordem Decrescente)
//
//        Complexidade.bubbleSort(vetorCemMil);
//
//        int[] vetorSelection = vetorCemMil.clone();
//        Complexidade.selectionSort(vetorSelection);
//
//        int[] vetorInsertion = vetorCemMil.clone();
//        Complexidade.insertionSort(vetorInsertion);
//
//
//        int[] vetorQuick = vetorCemMil.clone();
//        Complexidade.executarQuickSort(vetorQuick);
//
//        int[] vetorMerge = vetorCemMil.clone();
//        Complexidade.executarMergeSort(vetorMerge);


        int [] vetorCem = new int[100];
        for (int i = 0; i < vetorCem.length; i++) {
            vetorCem[i] = i;

        }
        System.out.println(Arrays.toString(vetorCem));
        //Ordem Crescente
        Complexidade.bubbleSort(vetorCem);

        int[] vetorSelection = vetorCem.clone();
        Complexidade.selectionSort(vetorSelection);

        int[] vetorInsertion = vetorCem.clone();
        Complexidade.insertionSort(vetorInsertion);


        int[] vetorQuick = vetorCem.clone();
        Complexidade.executarQuickSort(vetorQuick);

        int[] vetorMerge = vetorCem.clone();
        Complexidade.executarMergeSort(vetorMerge);

//        int[] vetorDezMil = new int[10000];
//
//        Random r = new Random();
//        for(int i =0 ; i < vetorDezMil.length; i++){
//            vetorDezMil[i]  = r.nextInt(10000);
//        }
//
//        Complexidade.bubbleSort(vetorDezMil);
//
//        int[] vetorSelection = vetorDezMil.clone();
//        Complexidade.selectionSort(vetorSelection);
//
//        int[] vetorInsertion = vetorDezMil.clone();
//        Complexidade.insertionSort(vetorInsertion);
//
//
//        int[] vetorQuick = vetorDezMil.clone();
//        Complexidade.executarQuickSort(vetorQuick);
//
//        int[] vetorMerge = vetorDezMil.clone();
//        Complexidade.executarMergeSort(vetorMerge);

    }
}
