import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pede o tamanho do vetor
        System.out.println("Digite o tamanho do vetor:");
        int n = sc.nextInt();
        int[] vetor = new int[n];

        // Pede os elementos do vetor
        System.out.println("Digite os elementos do vetor:");
        for (int i = 0; i < n; i++) {
            vetor[i] = sc.nextInt();
        }

        // Clona para aplicar os dois algoritmos
        int[] vetorBubble = vetor.clone();
        int[] vetorMerge = vetor.clone();

        // Ordena com BubbleSort
        BubbleSort.sort(vetorBubble);
        System.out.println("\nOrdenado com BubbleSort:");
        imprimir(vetorBubble);

        // Ordena com MergeSort
        MergeSort.sort(vetorMerge);
        System.out.println("Ordenado com MergeSort:");
        imprimir(vetorMerge);

        sc.close();
    }

    // Função auxiliar para imprimir vetores
    private static void imprimir(int[] vetor) {
        for (int v : vetor) {
            System.out.print(v + " ");
        }
        System.out.println();
    }
}


