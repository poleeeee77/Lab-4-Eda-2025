
public class Hospital {
    private java.util.Map<String, Paciente> salaEspera;
    private ColaPrioridadPacientes colaAtencion;          // heap de prioridad
    private ArbolPacientes historicoPacientes;            // árbol de atendidos

    public Hospital(HashPacientesEncadenado salaEsperaImpl) {
        this.salaEspera = salaEsperaImpl;                 // implementación concreta
        this.colaAtencion = new ColaPrioridadPacientes(); // heap que puede crecer
        this.historicoPacientes = new ArbolPacientes();
    }

    // Agrega a la sala y a la cola de prioridad
    public void registrarPaciente(Paciente p) {
        salaEspera.put(p.getId(), p);
        colaAtencion.insertar(p);
    }

    // Atiende el más prioritario: sale de sala y entra al histórico
    public Paciente atenderSiguiente() {
        Paciente p = colaAtencion.extraerMin();
        if (p != null) {
            salaEspera.remove(p.getId());
            historicoPacientes.insertar(p);
        }
        return p;
    }

    // Busca en la sala de espera
    public Paciente buscarPacienteActivo(String id) {
        return salaEspera.get(id);
    }

    // Busca en el histórico
    public Paciente buscarPacienteHistorico(String id) {
        return historicoPacientes.buscar(id);
    }
}
