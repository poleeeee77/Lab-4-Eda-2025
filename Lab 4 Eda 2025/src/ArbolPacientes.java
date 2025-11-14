import java.util.ArrayList;
import java.util.List;

// Árbol binario de búsqueda  ordenado por el id del paciente.
public class ArbolPacientes {

    // Nodo del árbol
    private static class Nodo {
        Paciente p;
        Nodo izq, der;
        Nodo(Paciente p) { this.p = p; }
    }

    private Nodo raiz; // raíz del ABB

    // Inserta un paciente en el árbol según su id
    public void insertar(Paciente p) {
        raiz = insertarRec(raiz, p);
    }

    private Nodo insertarRec(Nodo n, Paciente p) {
        if (n == null) return new Nodo(p);
        int cmp = p.getId().compareTo(n.p.getId());
        if (cmp < 0) n.izq = insertarRec(n.izq, p);
        else if (cmp > 0) n.der = insertarRec(n.der, p);
        else n.p = p; // reemplaza si ya existe
        return n;
    }

    // Busca un paciente por su id
    public Paciente buscar(String id) {
        Nodo n = raiz;
        while (n != null) {
            int cmp = id.compareTo(n.p.getId());
            if (cmp == 0) return n.p;
            if (cmp < 0) n = n.izq; else n = n.der;
        }
        return null;
    }

    // Devuelve los pacientes en orden alfabético por id
    public List<Paciente> obtenerPacientesEnOrden() {
        ArrayList<Paciente> res = new ArrayList<>();
        inOrder(raiz, res);
        return res;
    }

    private void inOrder(Nodo n, ArrayList<Paciente> res) {
        if (n == null) return;
        inOrder(n.izq, res);
        res.add(n.p);
        inOrder(n.der, res);
    }
}
