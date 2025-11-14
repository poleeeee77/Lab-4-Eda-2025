import java.util.Map;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import java.util.ArrayList;

public class HashPacientesSondeoLineal implements Map<String, Paciente> {

    // Guarda una clave y su paciente
    private static class Slot {
        String clave;
        Paciente valor;
        boolean eliminado; // indica si el espacio fue borrado
        Slot(String c, Paciente v) { clave = c; valor = v; eliminado = false; }
    }

    private Slot[] tabla; // arreglo de tamaño fijo
    private int m;        // cantidad de posiciones

    // Constructor: crea la tabla con m espacios vacíos
    public HashPacientesSondeoLineal(int m) {
        this.m = m;
        tabla = new Slot[m];
    }

    // Calcula el índice hash usando el id del paciente
    private int hash(String s) {
        int h = 0;
        for (int i = 0; i < s.length(); i++) {
            h = (31 * h + s.charAt(i)) % m;
        }
        return Math.abs(h);
    }

    // Inserta un paciente con sondeo lineal
    // Si existe, lo reemplaza y retorna el anterior.Si es nuevo, retorna null.
    public Paciente put(String id, Paciente p) {
        int idx = hash(id);
        int inicio = idx;
        int posEliminado = -1;

        while (true) {
            Slot s = tabla[idx];
            if (s == null) {
                if (posEliminado != -1) idx = posEliminado;
                tabla[idx] = new Slot(id, p);
                return null;
            } else if (s.eliminado) {
                if (posEliminado == -1) posEliminado = idx;
            } else if (s.clave.equals(id)) {
                Paciente old = s.valor;
                s.valor = p;
                return old;
            }
            idx = (idx + 1) % m; // pasa al siguiente espacio
            if (idx == inicio) return null; // si da la vuelta, tabla llena
        }
    }

    // Busca un paciente por id
    public Paciente get(Object key) {
        if (!(key instanceof String)) return null;
        String id = (String) key;
        int idx = hash(id);
        int inicio = idx;
        while (true) {
            Slot s = tabla[idx];
            if (s == null) return null;
            if (!s.eliminado && s.clave.equals(id)) return s.valor;
            idx = (idx + 1) % m;
            if (idx == inicio) return null;
        }
    }

    // Elimina un paciente  y retorna el valor
    public Paciente remove(Object key) {
        if (!(key instanceof String)) return null;
        String id = (String) key;
        int idx = hash(id);
        int inicio = idx;
        while (true) {
            Slot s = tabla[idx];
            if (s == null) return null;
            if (!s.eliminado && s.clave.equals(id)) {
                s.eliminado = true;
                return s.valor;
            }
            idx = (idx + 1) % m;
            if (idx == inicio) return null;
        }
    }

    // Metodos para que Map compile
    public int size() {
        int c = 0; for (Slot s : tabla) if (s != null && !s.eliminado) c++; return c;
    }
    public boolean isEmpty() { return size() == 0; }
    public boolean containsKey(Object key) { return get(key) != null; }
    public boolean containsValue(Object value) {
        if (!(value instanceof Paciente)) return false;
        for (Slot s : tabla) if (s != null && !s.eliminado) {
            if (s.valor == value || (s.valor != null && s.valor.equals(value))) return true;
        }
        return false;
    }
    public void putAll(Map<? extends String, ? extends Paciente> m0) {
        for (Entry<? extends String, ? extends Paciente> e : m0.entrySet()) put(e.getKey(), e.getValue());
    }
    public void clear() { for (int i = 0; i < m; i++) tabla[i] = null; }
    public Set<String> keySet() {
        Set<String> ks = new HashSet<String>();
        for (Slot s : tabla) if (s != null && !s.eliminado) ks.add(s.clave);
        return ks;
    }
    public Collection<Paciente> values() {
        ArrayList<Paciente> vs = new ArrayList<Paciente>();
        for (Slot s : tabla) if (s != null && !s.eliminado) vs.add(s.valor);
        return vs;
    }
    public Set<Entry<String, Paciente>> entrySet() {
        Set<Entry<String, Paciente>> es = new HashSet<Entry<String, Paciente>>();
        for (Slot s : tabla) if (s != null && !s.eliminado) {
            final String k = s.clave; final Paciente v = s.valor;
            es.add(new Entry<String, Paciente>() {
                public String getKey() { return k; }
                public Paciente getValue() { return v; }
                public Paciente setValue(Paciente value) { return null; }
            });
        }
        return es;
    }
}

