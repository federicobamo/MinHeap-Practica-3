import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    private static final BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        MinHeap heap = new MinHeap();
        System.out.println("=== Montículo mínimo ===");
        menu(heap);
        System.out.println("¡Hasta luego!");

    }

    public static void menu(MinHeap heap) throws IOException {
        int opcion = -1;
        do {
            mostrarOpciones();
            System.out.print("Elija una opción: ");
            try {
                opcion = Integer.parseInt(entrada.readLine().trim());

                switch (opcion) {
                    case 1 -> insertarValor(heap);
                    case 2 -> eliminarMinimo(heap);
                    case 3 -> verCima(heap);
                    case 4 -> convertirArreglo(heap);
                    case 5 -> heap.mostrar();
                    case 0 -> { }
                    default -> mostrarOpcionInvalida();
                }
            } catch (NumberFormatException e) {
                System.out.println("Debe escribir solo números enteros.");
            }
        } while (opcion != 0);

    }

    private static void mostrarOpciones() {
        System.out.println("\n----- MENÚ -----");
        System.out.println("1. Insertar un número");
        System.out.println("2. Eliminar el mínimo");
        System.out.println("3. Ver el mínimo (cima)");
        System.out.println("4. Convertir un arreglo en montículo");
        System.out.println("5. Ver el montículo");
        System.out.println("0. Salir");
    }

    private static void mostrarOpcionInvalida() {
        System.out.println("Opción no válida. Elija un número del 0 al 5.");
    }

    private static void insertarValor(MinHeap heap) throws IOException {
        System.out.print("Número a insertar (0 o mayor): ");
        int valor = Integer.parseInt(entrada.readLine().trim());
        if (valor < 0) {
            System.out.println("El montículo no acepta números negativos.");
            return;
        }
        heap.insertar(valor);
        System.out.println("Número " + valor + " insertado.");
    }

    private static void eliminarMinimo(MinHeap heap) {
        if (heap.estaVacio()) {
            System.out.println("El montículo está vacío.");
            return;
        }
        System.out.println("Se eliminó el mínimo: " + heap.eliminarMin());
    }

    private static void verCima(MinHeap heap) {
        if (heap.estaVacio()) {
            System.out.println("El montículo está vacío.");
            return;
        }
        System.out.println("El mínimo es: " + heap.peek());
    }

    private static void convertirArreglo(MinHeap heap) throws IOException {
        System.out.print("Números separados por espacios: ");
        String[] partes = entrada.readLine().trim().split("\\s+");
        int[] arreglo = new int[partes.length];
        for (int i = 0; i < partes.length; i++) {
            arreglo[i] = Integer.parseInt(partes[i]);
        }
        heap.heapify(arreglo);
        heap.mostrar();
    }
}