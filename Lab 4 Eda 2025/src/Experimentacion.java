import java.util.*;
public class Experimentacion {

    public static void main(String[] args) {
        exp1Monton();
        exp2Hash();
        exp3HashVsBST();
        exp4Simulacion(); // BONUS por categoría
    }

    // Experimento 1
    private static void exp1Monton() {
        int[] N = {10_000, 50_000, 100_000, 250_000, 500_000, 750_000, 1_000_000};
        Random r = new Random(42);

        System.out.println("EXP1;N;ns_insertar;ns_extraer");

        for (int n : N) {
            ColaPrioridadPacientes cola = new ColaPrioridadPacientes();

            // insertar n pacientes
            long t1 = System.nanoTime();
            for (int i = 0; i < n; i++) {
                Paciente p = new Paciente("P"+i, "Pac"+i, 1+r.nextInt(5), i);
                cola.insertar(p);
            }
            long t2 = System.nanoTime();


            long t3 = System.nanoTime();
            while (!cola.estaVacia()) cola.extraerMin();
            long t4 = System.nanoTime();

            System.out.println("EXP1;" + n + ";" + (t2 - t1) + ";" + (t4 - t3));
        }
    }

    // Experimento 2
    private static void exp2Hash() {
        final int M = 10007;
        final int LOTE = 1000;

        HashPacientesEncadenado enc = new HashPacientesEncadenado(M);
        HashPacientesSondeoLineal lin = new HashPacientesSondeoLineal(M);
        ArrayList<String> ids = new ArrayList<String>();

        Random r = new Random(42);

        System.out.println("EXP2;N;ns_put_enc;ns_get_enc;ns_put_lin;ns_get_lin");

        int total = 0;
        while (total < 9000) {

            // lote nuevo
            ArrayList<Paciente> nuevos = new ArrayList<Paciente>();
            for (int i = 0; i < LOTE; i++) {
                int idx = total + i;
                Paciente p = new Paciente("H"+idx, "Pac"+idx, 1+r.nextInt(5), idx);
                nuevos.add(p);
            }

            // insert encadenado
            long a1 = System.nanoTime();
            for (Paciente p : nuevos) enc.put(p.getId(), p);
            long a2 = System.nanoTime();

            // insert sondeo
            long b1 = System.nanoTime();
            for (Paciente p : nuevos) lin.put(p.getId(), p);
            long b2 = System.nanoTime();

            // se acumulan ids para búsquedas
            for (Paciente p : nuevos) ids.add(p.getId());
            total += LOTE;

            // 1000 consultas
            ArrayList<String> consultas = new ArrayList<String>();
            for (int i = 0; i < 1000; i++) {
                consultas.add(ids.get(r.nextInt(ids.size())));
            }

            // get encadenado
            long a3 = System.nanoTime();
            for (String id : consultas) enc.get(id);
            long a4 = System.nanoTime();

            // get sondeo
            long b3 = System.nanoTime();
            for (String id : consultas) lin.get(id);
            long b4 = System.nanoTime();

            System.out.println("EXP2;" + total + ";" + (a2-a1) + ";" + (a4-a3)
                    + ";" + (b2-b1) + ";" + (b4-b3));
        }
    }

    // Experimento 3
    private static void exp3HashVsBST() {
        int[] N = {10_000, 50_000, 100_000, 500_000, 1_000_000};
        final int K = 10_000;
        final int M = 10007;
        Random r = new Random(42);

        System.out.println("EXP3;caso;N;ns_put_hash;ns_get_hash;ns_put_bst;ns_get_bst");

        for (int n : N) {

            // promedio: ids aleatorios
            ArrayList<Integer> orden = new ArrayList<Integer>();
            for (int i = 0; i < n; i++) orden.add(i);
            Collections.shuffle(orden, r);

            HashPacientesEncadenado hashProm = new HashPacientesEncadenado(M);
            ArbolPacientes bstProm = new ArbolPacientes();

            long h1 = System.nanoTime();
            for (int x : orden) {
                Paciente p = new Paciente("R"+x, "Pac"+x, 1+(x%5), 0);
                hashProm.put(p.getId(), p);
            }
            long h2 = System.nanoTime();

            long b1 = System.nanoTime();
            for (int x : orden) {
                Paciente p = new Paciente("R"+x, "Pac"+x, 1+(x%5), 0);
                bstProm.insertar(p);
            }
            long b2 = System.nanoTime();

            ArrayList<String> consultas = new ArrayList<String>();
            for (int i = 0; i < K; i++) {
                int x = orden.get(r.nextInt(orden.size()));
                consultas.add("R"+x);
            }

            long h3 = System.nanoTime();
            for (String id : consultas) hashProm.get(id);
            long h4 = System.nanoTime();

            long b3 = System.nanoTime();
            for (String id : consultas) bstProm.buscar(id);
            long b4 = System.nanoTime();

            System.out.println("EXP3;PROM;" + n + ";" + (h2-h1) + ";" + (h4-h3)
                    + ";" + (b2-b1) + ";" + (b4-b3));

            //  peor caso: ids ordenados
            HashPacientesEncadenado hashPeor = new HashPacientesEncadenado(M);
            ArbolPacientes bstPeor = new ArbolPacientes();

            long h5 = System.nanoTime();
            for (int x = 0; x < n; x++) {
                Paciente p = new Paciente("Q"+x, "Pac"+x, 1+(x%5), 0);
                hashPeor.put(p.getId(), p);
            }
            long h6 = System.nanoTime();

            long b5 = System.nanoTime();
            for (int x = 0; x < n; x++) {
                Paciente p = new Paciente("Q"+x, "Pac"+x, 1+(x%5), 0);
                bstPeor.insertar(p);
            }
            long b6 = System.nanoTime();

            ArrayList<String> consultas2 = new ArrayList<String>();
            for (int i = 0; i < K; i++) {
                int x = r.nextInt(n);
                consultas2.add("Q"+x);
            }

            long h7 = System.nanoTime();
            for (String id : consultas2) hashPeor.get(id);
            long h8 = System.nanoTime();

            long b7 = System.nanoTime();
            for (String id : consultas2) bstPeor.buscar(id);
            long b8 = System.nanoTime();

            System.out.println("EXP3;PEOR;" + n + ";" + (h6-h5) + ";" + (h8-h7)
                    + ";" + (b6-b5) + ";" + (b8-b7));
        }
    }

    // Experimento 4 y bonus
    private static void exp4Simulacion() {
        Random r = new Random(42);
        simularExp4("EXP4A", 10, 15, r); // flujo normal
        simularExp4("EXP4B", 8, 15, r);  // sobrecarga
    }

    // categorías según porcentaje
    private static int generarCategoria(Random r) {
        double u = r.nextDouble();
        if (u < 0.10) return 1;
        if (u < 0.25) return 2;
        if (u < 0.43) return 3;
        if (u < 0.70) return 4;
        return 5;
    }

    // Simulador completo con BONUS
    private static void simularExp4(String nombre, int cadaLlegada, int cadaAtencion, Random r) {
        int minutos = 24 * 60; // 1440 minutos

        HashPacientesEncadenado sala = new HashPacientesEncadenado(5000);
        ColaPrioridadPacientes cola = new ColaPrioridadPacientes();

        int totalLlegan = 0;
        int totalAtendidos = 0;
        long sumaEspera = 0;

        int[] llegadosCat = new int[6];
        int[] atendidosCat = new int[6];
        long[] sumaEsperaCat = new long[6];

        System.out.println(nombre + ";totalLlegan;atendidos;promEsperaMin");

        int id = 0;

        for (int t = 0; t < minutos; t++) {

            // llegada
            if (t % cadaLlegada == 0) {
                int c = generarCategoria(r);
                Paciente p = new Paciente(nombre+"_L"+id, "Pac"+id, c, t);
                sala.put(p.getId(), p);
                cola.insertar(p);
                totalLlegan++;
                llegadosCat[c]++;
                id++;
            }

            // atención
            if (t % cadaAtencion == 0) {
                if (!cola.estaVacia()) {
                    Paciente p = cola.extraerMin();
                    sala.remove(p.getId());
                    int c = p.getCategoria();
                    int espera = t - (int)p.getTiempoLlegada();

                    atendidosCat[c]++;
                    sumaEsperaCat[c] += espera;
                    totalAtendidos++;
                    sumaEspera += espera;
                }
            }
        }

        double prom = (totalAtendidos > 0) ? (double)sumaEspera / totalAtendidos : 0.0;
        System.out.println(nombre + ";" + totalLlegan + ";" + totalAtendidos + ";" + prom);

        // Bonus: por categoría
        for (int c = 1; c <= 5; c++) {
            int pendientes = llegadosCat[c] - atendidosCat[c];
            double promCat = atendidosCat[c] > 0 ? (double)sumaEsperaCat[c] / atendidosCat[c] : 0.0;
            System.out.println(nombre + "_CAT;" + c + ";" + llegadosCat[c] + ";" +
                    atendidosCat[c] + ";" + pendientes + ";" + promCat);
        }
    }
}

