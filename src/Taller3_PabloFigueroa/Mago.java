package Taller3_PabloFigueroa;
import java.util.ArrayList;
public class Mago implements Puntuable {
    private String nombre;
    private ArrayList<Hechizo> hechizos = new ArrayList<>();
    public Mago(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public ArrayList<Hechizo> getHechizos(){ return hechizos; }
    public void agregarHechizo(Hechizo hechizo) {
        hechizos.add(hechizo);
    }
    public void quitarHechizo(Hechizo hechizo) {
        hechizos.remove(hechizo);
    }
    public boolean tieneHechizo(String nombreHechizo) {
        for (Hechizo h : hechizos) {
            if (h.getNombre().equals(nombreHechizo)) return true;
        }
        return false;
    }
    @Override
    public int calcularPuntaje() {
        int total = 0;
        for (Hechizo h : hechizos) {
            total += h.calcularPuntaje();
        }
        return total;
    }
    public String aLineaArchivo() {
        String linea = nombre + ";";
        for (int i = 0; i < hechizos.size(); i++) {
            linea += hechizos.get(i).getNombre();
            if (i < hechizos.size() - 1) linea += "|";
        }
        return linea;
    }
    public String descripcion() {
        return nombre + " | Hechizos: " + hechizos.size();
    }
}
