package ordenamientodatos;

public class SistemaOrdenamiento {
    public static void main(String[] args) {
        int[] notas = {14, 18, 11, 20, 9, 16, 13, 15, 8, 19};

        System.out.println("SISTEMA DE ORDENAMIENTO DE CALIFICACIONES\n");
        System.out.println("CALIFICACIONES ORIGINALES");
        mostrarNotas(notas);

        System.out.println("\n--- BUBBLE SORT ASCENDENTE (OPTIMIZADO) ---");
        ordenarAscendente(notas);
        System.out.println("CALIFICACIONES ORDENADAS (ASCENDENTE):");
        mostrarNotas(notas);

        System.out.println("\n--- BUBBLE SORT DESCENDENTE (OPTIMIZADO) ---");
        ordenarDescendente(notas);
        System.out.println("CALIFICACIONES ORDENADAS (DESCENDENTE):");
        mostrarNotas(notas);
    }

    public static void mostrarNotas(int[] notas) {
        for (int nota : notas) {
            System.out.print(nota + " ");
        }
        System.out.println();
    }

    public static void ordenarAscendente(int[] notas) {
        for (int i = 0; i < notas.length - 1; i++) {
            boolean intercambio = false;
            for (int j = 0; j < notas.length - 1 - i; j++) {
                if (notas[j] > notas[j + 1]) {
                    int aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                    intercambio = true;
                }
            }
            System.out.print("Pasada " + (i + 1) + ": ");
            mostrarNotas(notas);
            if (!intercambio) {
                break;
            }
        }
    }

    public static void ordenarDescendente(int[] notas) {
        for (int i = 0; i < notas.length - 1; i++) {
            boolean intercambio = false;
            for (int j = 0; j < notas.length - 1 - i; j++) {
                if (notas[j] < notas[j + 1]) {
                    int aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                    intercambio = true;
                }
            }
            if (!intercambio) {
                break;
            }
        }
    }
}
