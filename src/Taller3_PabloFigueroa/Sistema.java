package Taller3_PabloFigueroa;

import java.io.*;
import java.util.*;
public class Sistema {
    private ArrayList<Hechizo> hechizos = new ArrayList<>();
    private ArrayList<Mago> magos = new ArrayList<>();
    // carga archivos 
    public void cargarHechizos() throws IOException {
        Scanner archivo = new Scanner(new File("Hechizos.txt"), "UTF-8");
        while (archivo.hasNextLine()) {
            String linea = archivo.nextLine().trim();
            String[] campos = linea.split(";");
            hechizos.add(crearHechizo(campos[0], campos[1], Integer.parseInt(campos[2]), campos[3]));
        }
        archivo.close();
    }
    public void cargarMagos() throws IOException {
        Scanner archivo = new Scanner(new File("Magos.txt"), "UTF-8");
        while (archivo.hasNextLine()) {
            String linea = archivo.nextLine().trim();
            String[] campos = linea.split(";");
            Mago mago = new Mago(campos[0]);
            for (String nombreHechizo : campos[1].split("\\|")) {
                Hechizo hechizo = buscarHechizo(nombreHechizo);
                if (hechizo != null) {
                    mago.agregarHechizo(hechizo);
                }
            }
            magos.add(mago);
        }
        archivo.close();
    }
    private Hechizo crearHechizo(String nombre, String tipo, int daño, String extra) {
        switch (tipo) {
            case "Fuego":
                return new HechizoFuego(nombre, daño, Integer.parseInt(extra));
            case "Tierra":
                return new HechizoTierra(nombre, daño, Integer.parseInt(extra));
            case "Planta": {
                String[] d = extra.split(",");
                return new HechizoPlanta(nombre, daño,Integer.parseInt(d[0]), Integer.parseInt(d[1]));
            }
            default: {
                String[] d = extra.split(",");
                return new HechizoAgua(nombre, daño, Integer.parseInt(d[0]), Integer.parseInt(d[1]));
            }
        }
    }

    // guardado
    public void guardarHechizos() throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("Hechizos.txt"));
        for (Hechizo h : hechizos) {
            bw.write(h.aLineaArchivo());
            bw.newLine();
        }
        bw.close();
    }
    public void guardarMagos() throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("Magos.txt"));
        for (Mago m : magos) {
            bw.write(m.aLineaArchivo());
            bw.newLine();
        }
        bw.close();
    }
    public Hechizo buscarHechizo(String nombre) {
        for (Hechizo h : hechizos) {
            if (h.getNombre().equals(nombre)) return h;
        }
        return null;
    }
    public Mago buscarMago(String nombre) {
        for (Mago m : magos) {
            if (m.getNombre().equals(nombre)) return m;
        }
        return null;
    }
    public void agregarHechizo(String nombre, String tipo, int daño, String extra) {
        hechizos.add(crearHechizo(nombre, tipo, daño, extra));
    }
    public void modificarHechizo(Hechizo viejo, String nombre, String tipo,
                          int daño, String extra) {
        Hechizo nuevo = crearHechizo(nombre, tipo, daño, extra);
        hechizos.set(hechizos.indexOf(viejo), nuevo);
        for (Mago m : magos) {
            if (m.tieneHechizo(viejo.getNombre())) {
                m.quitarHechizo(viejo);
                m.agregarHechizo(nuevo);
            }
        }
    }
    public void eliminarHechizo(Hechizo hechizo) {
        hechizos.remove(hechizo);
        for (Mago m : magos) m.quitarHechizo(hechizo);
    }
    public void agregarMago(Mago mago) { magos.add(mago); }
    public void eliminarMago(Mago mago) { magos.remove(mago); }
    public ArrayList<Hechizo> getHechizos() { return hechizos; }
    public ArrayList<Mago> getMagos() { return magos; }
    public ArrayList<Hechizo> hechizosOrdenadosPorPuntaje() {
        ArrayList<Hechizo> copia = new ArrayList<>(hechizos);
        Collections.sort(copia, new Comparator<Hechizo>() {
            @Override
            public int compare(Hechizo a, Hechizo b) {
                return b.calcularPuntaje() - a.calcularPuntaje();
            }
        });
        return copia;
    }
    public ArrayList<Mago> magosOrdenadosPorPuntaje() {
        ArrayList<Mago> copia = new ArrayList<>(magos);
        Collections.sort(copia, new Comparator<Mago>() {
            @Override
            public int compare(Mago a, Mago b) {
                return b.calcularPuntaje() - a.calcularPuntaje();
            }
        });
        return copia;
    }
}
