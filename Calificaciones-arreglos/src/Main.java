import java.util.Scanner;
public class Main {
    public static int[] capturarCalificaciones() {
        Scanner entrada = new Scanner(System.in);
        int[] calificaciones = new int[10];
        for (int i = 0; i < calificaciones.length; i++) {
            do {
                System.out.print("Ingresa la calificacion del alumno "
                        + (i + 1) + ": ");
                calificaciones[i] = entrada.nextInt();

                if (calificaciones[i] < 0 || calificaciones[i] > 100) {
                    System.out.println("Calificacion no valida. "
                            + "Ingresa un valor entre 0 y 100.");
                }
            } while (calificaciones[i] < 0 || calificaciones[i] > 100);
        }
        return calificaciones;
    }
    public static void mostrarCalificaciones(int[] calificaciones) {
        System.out.println("\nCalificaciones :");
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println("Alumno " + (i + 1) + ": "
                    + calificaciones[i]);
        }
    }
    public static int contarAprobados(int[] calificaciones) {
        int aprobados = 0;
        for (int i = 0; i < calificaciones.length; i++) {
            if (calificaciones[i] >= 70) {
                aprobados++;
            }
        }
        return aprobados;
    }
    public static int contarReprobados(int[] calificaciones) {
        int reprobados = 0;

        for (int i = 0; i < calificaciones.length; i++) {
            if (calificaciones[i] < 70) {
                reprobados++;
            }
        }
        return reprobados;
    }
    public static void main(String[] args) {
        int[] calificaciones = capturarCalificaciones();
        mostrarCalificaciones(calificaciones);
        System.out.println("\nAlumnos aprobados: "
                + contarAprobados(calificaciones));
        System.out.println("Alumnos reprobados: "
                + contarReprobados(calificaciones));
    }
}