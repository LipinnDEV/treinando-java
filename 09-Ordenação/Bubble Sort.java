import java.util.Arrays;
public class Main {
    public static void main(String[] args) {

        int[] numeros = {5, 2, 8, 1, 3, 9, 4, 7, 6};

        System.out.println("Array original:");
        System.out.println(Arrays.toString(numeros));

        bubbleSort(numeros);

        System.out.println("\nArray ordenado:");
        System.out.println(Arrays.toString(numeros));
    }

    public static void bubbleSort(int[] numeros) {

        int tamanho = numeros.length;

        for (int i = 0; i < tamanho - 1; i++) {

            boolean houveTroca = false;

            for (int j = 0; j < tamanho - 1 - i; j++) {

                if (numeros[j] > numeros[j + 1]) {

                    int temporario = numeros[j];

                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temporario;

                    houveTroca = true;
                }
            }

            if (!houveTroca) {
                break;
            }
        }
    }
}
