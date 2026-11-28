import java.util.ArrayList;

public class MinHeap {

    // Atributos
    private ArrayList<Integer> monticulo;

    // Métodos
    // Constructor

    public MinHeap() {
        monticulo = new ArrayList<>();
    }

    //Operaciones

    public boolean estaVacio() {

        return monticulo.isEmpty();
    }

    private int getPadre(int i) {
        return (i - 1) / 2;
    }

    private int getIzq(int i) {
        return (2 * i) + 1;
    }

    private int getDer(int i) {
        return (2 * i) + 2;
    }


    private void intercambiar(int i, int j) {
        int temp = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temp);
    }

    public void insertar(int nodo) {
        if (nodo < 0) {
            System.out.println("El montículo no puede almacenar datos negativos\n");
            return;
        }
        monticulo.add(nodo);
        upHeapify(monticulo.size() - 1);
    }

    private void upHeapify(int i) {
        if (i == 0) {
            return; // la cima no tiene padre
        }
        int padre = getPadre(i);
        if (monticulo.get(i) < monticulo.get(padre)) {
            intercambiar(i, padre);
            upHeapify(padre);
        }
    }

    public int eliminarMin() {
        if (estaVacio()) {
            System.out.println("El montículo está vacío");
            return -1;
        }
        int cima = monticulo.getFirst();
        int ultimo = monticulo.removeLast();
        if (!estaVacio()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }
        return cima;
    }

    private void downHeapify(int i) {

        int menor = i;
        int izq = getIzq(i);
        int der = getDer(i);
        if (izq < monticulo.size()
                && monticulo.get(izq) < monticulo.get(menor)) {
            menor = izq;
        }
        if (der < monticulo.size() && monticulo.get(der) < monticulo.get(menor)) {
            menor = der;
        }
        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor);
        }
    }

    public int peek() {
        if (estaVacio()) {
            System.out.println("El montículo está vacío");
            return -1;
        }
        return monticulo.getFirst();
    }

    public void heapify(int[] arreglo) {
        // Verificar que el parámetro arreglo no contenga números negativos
        for (int valor : arreglo) {
            if (valor < 0) {
                System.out.println("Hay números negativos: el montículo no cambió");
                return;
            }
        }
        // Vaciar lo que actualmente haya en el atributo monticulo
        monticulo.clear();
        for (int valor : arreglo) {
            monticulo.add(valor);
        }
        //Ordenar el arreglo recibido para que cumpla con el principio de ordenamiento
        for (int i = getPadre(monticulo.size() - 1); i >= 0; i--) {
            downHeapify(i);
        }
    }

    public void mostrar() {
        if (estaVacio()) {
            System.out.println("El montículo está vacío");
            return;
        }

        System.out.println("Arreglo: " + monticulo);
        int inicio = 0;
        int cantidad = 1;
        int nivel = 0;
        while (inicio < monticulo.size()) {
            int fin = Math.min(inicio + cantidad, monticulo.size());
            System.out.println("Nivel " + nivel + ": " + monticulo.subList(inicio, fin));
            inicio = fin;
            cantidad *= 2;
            nivel++;
        }
    }
}