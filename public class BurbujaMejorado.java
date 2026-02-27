public class BurbujaMejorado {

    public static void bubbleSortMejorado(int[] arreglo) {

        int n = arreglo.length;
        boolean intercambio;

        for (int i = 0; i < n - 1; i++) {

            intercambio = false; // bandera para verificar si hubo cambios

            for (int j = 0; j < n - 1 - i; j++) {

                if (arreglo[j] > arreglo[j + 1]) {

                    // Intercambio
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;

                    intercambio = true;
                }
            }

            // Si no hubo intercambios, el arreglo ya está ordenado
            if (!intercambio) {
                break;
            }
        }
    }

    public static void main(String[] args) {

        int[] numeros = {5, 3, 8, 4, 2};

        System.out.println("Arreglo original:");
        for (int num : numeros) {
            System.out.print(num + " ");
        }

        bubbleSortMejorado(numeros);

        System.out.println("\n\nArreglo ordenado:");
        for (int num : numeros) {
            System.out.print(num + " ");
        }
    }
}