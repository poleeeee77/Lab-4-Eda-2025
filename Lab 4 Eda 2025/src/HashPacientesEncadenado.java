import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import java.util.ArrayList;

public class HashPacientesEncadenado implements Map<String, Paciente> {

    // Par (guarda una clave (id) y un paciente)
    private static class Par {
        String clave;
        Paciente valor;
        Par(String c, Paciente v) {
            clave = c;
            valor = v;
        }
    }
    private LinkedList<Par>[] tabla; // arreglo de listas
    private int m;                   // tamaño de la tabla

    // Constructor(crea la tabla con m posiciones vacías)
    public HashPacientesEncadenado(int m) {
        this.m = m;
        tabla = new LinkedList[m];
        for (int i = 0; i < m; i++) {
            tabla[i] = new LinkedList<Par>(); // cada posición parte con una lista vacía
        }
    }
    // Metodo hash(convierte la clave en una posicion valida del arreglo)
    private int hash(String s) {
        int h = 0;
        for (int i = 0; i < s.length(); i++) {
            h = (31 * h + s.charAt(i)) % m; // multiplico por 31 para mezclar los caracteres
        }
        return Math.abs(h); // se asegura de que sea positivo
    }

    // Inserta o reemplaza un paciente.Si la clave ya existe,actualiza el paciente.Si no,lo agrega en la lista correspondiente
    public Paciente put(String id, Paciente p) {
        int pos = hash(id);
        for (Par par : tabla[pos]) {
            if (par.clave.equals(id)) {
                Paciente viejo = par.valor; // guarda el valor antiguo
                par.valor = p;              // reemplaza por el nuevo
                return viejo;               // devuelve el antiguo
            }
        }
        tabla[pos].add(new Par(id, p)); // si no estaba, se agrega al final de la lista
        return null;
    }

    // Busca un paciente por su id,recorre la lista en la posicion correspondiente y retorna el paciente si encuentra la clave
    public Paciente get(Object key) {
        if (!(key instanceof String)) return null;
        String id = (String) key;
        int pos = hash(id);
        for (Par par : tabla[pos]) {
            if (par.clave.equals(id)) {
                return par.valor; // retorna el paciente encontrado
            }
        }
        return null; // si no está, retorna null
    }

    // Elimina un paciente
    // Busca el id dentro de la lista y si lo encuentra, lo elimina.
    public Paciente remove(Object key) {
        if (!(key instanceof String)) return null;
        String id = (String) key;
        int pos = hash(id);
        for (int i = 0; i < tabla[pos].size(); i++) {
            Par par = tabla[pos].get(i);
            if (par.clave.equals(id)) {
                tabla[pos].remove(i); // se elimina de la lista
                return par.valor;     // retorna el paciente eliminado
            }
        }
        return null;
    }

    // Métodos  para que compile el Map

    // Cuenta cuántos pacientes hay en total
    public int size() {
        int cont = 0;
        for (LinkedList<Par> b : tabla) cont += b.size();
        return cont;
    }

    // Retorna true si no hay ningún paciente
    public boolean isEmpty() {
        return size() == 0;
    }

    // Dice si existe una clave
    public boolean containsKey(Object key) {
        return get(key) != null;
    }

    // Revisa si un paciente específico está guardado
    public boolean containsValue(Object value) {
        if (!(value instanceof Paciente)) return false;
        for (LinkedList<Par> b : tabla)
            for (Par p : b)
                if (p.valor == value || (p.valor != null && p.valor.equals(value)))
                    return true;
        return false;
    }

    // Inserta varios pacientes a la vez
    public void putAll(Map<? extends String, ? extends Paciente> m0) {
        for (Entry<? extends String, ? extends Paciente> e : m0.entrySet()) {
            put(e.getKey(), e.getValue());
        }
    }

    // Vacía completamente la tabla
    public void clear() {
        for (int i = 0; i < m; i++) {
            tabla[i].clear();
        }
    }

    // Devuelve las claves guardadas (id de pacientes)
    public Set<String> keySet() {
        Set<String> claves = new HashSet<String>();
        for (LinkedList<Par> b : tabla)
            for (Par p : b)
                claves.add(p.clave);
        return claves;
    }

    // Devuelve todos los pacientes en una lista
    public Collection<Paciente> values() {
        ArrayList<Paciente> lista = new ArrayList<Paciente>();
        for (LinkedList<Par> b : tabla)
            for (Par p : b)
                lista.add(p.valor);
        return lista;
    }

    // Devuelve los pares clave-valor del mapa
    public Set<Entry<String, Paciente>> entrySet() {
        Set<Entry<String, Paciente>> entradas = new HashSet<Entry<String, Paciente>>();
        for (LinkedList<Par> b : tabla)
            for (Par p : b) {
                final String k = p.clave;
                final Paciente v = p.valor;
                entradas.add(new Entry<String, Paciente>() {
                    public String getKey() { return k; }
                    public Paciente getValue() { return v; }
                    public Paciente setValue(Paciente value) { return null; }
                });
            }
        return entradas;
    }
}

