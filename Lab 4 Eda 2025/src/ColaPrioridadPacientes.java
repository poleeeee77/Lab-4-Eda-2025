
public class ColaPrioridadPacientes {
    private Paciente[] arr;   // arreglo que guarda los pacientes
    private int tamano;       // cantidad de pacientes en el montón
    private int capacidad;    // tamaño actual del arreglo

    // Constructor: capacidad inicial de 100 pacientes
    public ColaPrioridadPacientes() {
        capacidad = 100;
        arr = new Paciente[capacidad];
        tamano = 0;
    }

    // Duplica el arreglo si se llena
    private void asegurarCapacidad() {
        if (tamano == capacidad) {
            Paciente[] nuevo = new Paciente[capacidad * 2];
            for (int i = 0; i < tamano; i++) {
                nuevo[i] = arr[i];
            }
            arr = nuevo;
            capacidad = capacidad * 2;
        }
    }

    // Retorna true si no hay pacientes en la cola
    public boolean estaVacia() {
        return tamano == 0;
    }

    // Inserta un paciente en el heap y lo acomoda en su posición correcta
    public void insertar(Paciente p) {
        asegurarCapacidad();
        arr[tamano] = p;     // agrega al final
        subir(tamano);       // acomoda hacia arriba si corresponde
        tamano++;
    }

    // Retorna el paciente con mayor prioridad
    public Paciente obtenerMin() {
        if (tamano == 0) return null;
        return arr[0]; // el primero siempre es el de mayor prioridad
    }

    // Extrae el paciente con mayor prioridad y reordena el heap
    public Paciente extraerMin() {
        if (tamano == 0) return null;
        Paciente min = arr[0];
        arr[0] = arr[tamano - 1]; // mover el último a la raíz
        tamano--;
        bajar(0); // reordenar hacia abajo
        return min;
    }

    // Reordena hacia arriba (sube el paciente si tiene más prioridad que su padre)
    private void subir(int i) {
        while (i > 0) {
            int padre = (i - 1) / 2;
            if (arr[i].compareTo(arr[padre]) < 0) {
                Paciente aux = arr[i];
                arr[i] = arr[padre];
                arr[padre] = aux;
                i = padre;
            } else {
                break;
            }
        }
    }

    // Reordena hacia abajo (baja el paciente si tiene menos prioridad que sus hijos)
    private void bajar(int i) {
        while (true) {
            int izq = 2 * i + 1;
            int der = 2 * i + 2;
            int menor = i;

            if (izq < tamano && arr[izq].compareTo(arr[menor]) < 0) menor = izq;
            if (der < tamano && arr[der].compareTo(arr[menor]) < 0) menor = der;

            if (menor != i) {
                Paciente aux = arr[i];
                arr[i] = arr[menor];
                arr[menor] = aux;
                i = menor;
            } else {
                break;
            }
        }
    }
}
