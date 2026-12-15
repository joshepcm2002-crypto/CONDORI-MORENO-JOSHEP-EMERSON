package ordenamientodatos;

public class RegistroCalificaciones {
    public static void main(String[] args) {
        int[] calificaciones = {14, 18, 11, 20, 15};

        System.out.println("REGISTRO DE CALIFICACIONES");
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println("Estudiante " + (i + 1) + ": " + calificaciones[i]);
        }

        // Reto adicional: mayor y menor sin metodos de ordenamiento
        int mayor = calificaciones[0];
        int menor = calificaciones[0];
        for (int i = 1; i < calificaciones.length; i++) {
            if (calificaciones[i] > mayor) {
                mayor = calificaciones[i];
            }
            if (calificaciones[i] < menor) {
                menor = calificaciones[i];
            }
        }

        System.out.println("\nCalificacion mas alta: " + mayor);
        System.out.println("Calificacion mas baja: " + menor);
    }
}
