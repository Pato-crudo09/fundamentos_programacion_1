public class Main {
    static int[] calificaciones = {55, 68, 72, 90, 61, 98, 45, 77, 83, 59};
    public static void mostrarOriginal() {
        System.out.println("Calificaciones originales:");

        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + calificaciones[i]);
        }
    }
    public static void aplicarCurva() {
        for (int i = 0; i < calificaciones.length; i++) {
            calificaciones[i] += 5;

            if (calificaciones[i] > 100) {
                calificaciones[i] = 100;
            }
        }
    }
    public static void mostrarModificado() {
        System.out.println("\nCalificaciones con curva:");

        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + calificaciones[i]);
        }
    }
    public static int contarAprobados() {
        int aprobados = 0;

        for (int i = 0; i < calificaciones.length; i++) {
            if (calificaciones[i] >= 70) {
                aprobados++;
            }
        }
        return aprobados;
    }
    public static void main(String[] args) {
        mostrarOriginal();
        aplicarCurva();
        mostrarModificado();

        System.out.println("\nAlumnos aprobados después de la curva: "
                + contarAprobados());
    }
}