package ordenamientodatos;

public class SistemaNotas {
    public static void main(String[] args) {
        int[] notas = {12, 16, 9, 18, 14};

        System.out.println("SISTEMA DE ADMINISTRACION DE NOTAS\n");
        System.out.println("Cantidad de estudiantes: " + notas.length);

        System.out.println("\nCALIFICACIONES INICIALES");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Posicion " + i + ": " + notas[i]);
        }

        System.out.println("\nMODIFICANDO CALIFICACION...");
        notas[2] = 15; // Tercer estudiante (indice 2)

        System.out.println("\nCALIFICACIONES ACTUALIZADAS");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Posicion " + i + ": " + notas[i]);
        }

        // Reto adicional: mayor y menor sin ordenamiento
        int mayor = notas[0];
        int menor = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > mayor) mayor = notas[i];
            if (notas[i] < menor) menor = notas[i];
        }
        System.out.println("\nNota mas alta: " + mayor);
        System.out.println("Nota mas baja: " + menor);
    }
}
