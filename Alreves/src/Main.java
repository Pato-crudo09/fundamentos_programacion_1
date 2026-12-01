public class Main {
    public static void mostrar(int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
    }

    public static void invertir(int[] numeros) {
        int inicio = 0;
        int fin = numeros.length - 1;

        while (inicio < fin) {
            int auxiliar = numeros[inicio];
            numeros[inicio] = numeros[fin];
            numeros[fin] = auxiliar;

            inicio++;
            fin--;
        }
    }
    public static int buscar(int[] numeros, int numero) {
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == numero) {
                return i + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        int[] numeros = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};

        System.out.println("Arreglo original:");
        mostrar(numeros);

        invertir(numeros);

        System.out.println("Arreglo invertido:");
        mostrar(numeros);

        System.out.println("Buscar el 20:");
        System.out.println("Posicion: " + buscar(numeros, 20));

        System.out.println("Buscar el 99:");
        System.out.println("Posicion: " + buscar(numeros, 99));
    }
}