package ordenamientodatos;

public class SistemaIntercambio {
    public static void main(String[] args) {
        int[] notas = {17, 10, 15, 8, 19};

        System.out.println("SISTEMA DE COMPARACION E INTERCAMBIO\n");
        System.out.println("CALIFICACIONES ORIGINALES");
        mostrarArreglo(notas);

        System.out.println("\nCOMPARANDO POSICIONES 0 Y 1");
        if (notas[0] > notas[1]) {
            System.out.println(notas[0] + " es mayor que " + notas[1]);
            int temporal = notas[0];
            notas[0] = notas[1];
            notas[1] = temporal;
        }

        System.out.println("DESPUES DEL PRIMER INTERCAMBIO");
        mostrarArreglo(notas);

        System.out.println("\nINTERCAMBIANDO POSICIONES 2 Y 3");
        intercambiar(notas, 2, 3);
        System.out.println("RESULTADO FINAL");
        mostrarArreglo(notas);

        // Reto adicional
        System.out.println("\nRETO ADICIONAL");
        compararDosNumeros(notas[0], notas[4]);
    }

    public static void intercambiar(int[] arreglo, int pos1, int pos2) {
        int temporal = arreglo[pos1];
        arreglo[pos1] = arreglo[pos2];
        arreglo[pos2] = temporal;
    }

    public static void mostrarArreglo(int[] arreglo) {
        for (int n : arreglo) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    public static void compararDosNumeros(int a, int b) {
        if (a > b) {
            System.out.println("Mayor: " + a + " | Menor: " + b);
        } else if (b > a) {
            System.out.println("Mayor: " + b + " | Menor: " + a);
        } else {
            System.out.println("Ambos numeros son iguales (" + a + ")");
        }
    }
}
