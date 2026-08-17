import java.util.ArrayList;
import java.util.Scanner;
import java.util.ArrayList;
public class Main {

    static int somaVetor(int[] vetor, int i){

        if(i == vetor.length){
            return 0;
        }
        return vetor[i] + somaVetor(vetor, i + 1);
    }


    static int fatorial(int n){
        if(n <= 1){
            return 1;
        }
        return n * fatorial(n - 1);


    }

    static void imprimirPares(int n){
        if(n < 0){
            return;
        }
        imprimirPares(n-1);
        if(n % 2 == 0){
            System.out.println(n);
        }

    }

    static int menorVetor(int[] vetor, int i){
        if(i == vetor.length - 1){
            return vetor [i];

                                                                                                                                                                                       }
        int restoVetor = menorVetor(vetor, i + 1);

        if(vetor[i] < restoVetor){
            return vetor[i];
        }else{
            return restoVetor;
        }
    }

    static void insertionSort(int[] vetor){

        for(int i = 1; i < vetor.length; i++){
            int chave = vetor[i];
            int j = i-1;

            while(j>=0 && chave < vetor[j]){
                vetor[j+1] = vetor[j];
                j = j-1;
            }

            vetor[j+1] = chave;
        }

    }

    static int numeroDeOcorrencia(int[] vetor, int i, int numero){
        if(i == vetor.length){
            return 0;
        }

        if (vetor[i] == numero) {
            return 1 + numeroDeOcorrencia(vetor, i + 1, numero);
        }

        return numeroDeOcorrencia(vetor, i + 1, numero);
    }

    static void contagemCrescente(int n){
        if(n < 0){
            return;
        }
        contagemCrescente(n-1);
        if(n >= 0){
            System.out.println(n);
        }
    }


    static void contagemRegressiva(int n){
        if(n < 0){
            return;
        }
        if(n >= 0){
            System.out.println(n);
        }
        contagemRegressiva(n - 1);

    }

    static int soma(int n){
        if(n < 0){
            return 0;
        }
        return n + soma(n - 1);
    }

    static int potencia(int base, int expoente){
        if(expoente == 0){
            return 1;
        }

        return base * potencia(base, expoente - 1);
    }

    public static void main(String[] args) {
         int[] vetor = {-7, 1, 23, 12,-10, 3, 0};

       // System.out.println(menorVetor(vetor, 1));

      //  imprimirPares(10);

       // contagemCrescente(5);

      //  contagemRegressiva(10);

       // System.out.println(soma(5));

      //  System.out.println( potencia(2, 4));
        insertionSort(vetor);
        System.out.println();


    }






}