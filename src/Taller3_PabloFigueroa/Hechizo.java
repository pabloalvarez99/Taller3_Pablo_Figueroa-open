package Taller3_PabloFigueroa;
public abstract class Hechizo implements Puntuable {
    private String nombre;
    private String tipo;
    private int daño;
    public Hechizo(String nombre, String tipo, int daño) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.daño = daño;
    }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getDaño() { return daño; }
    public abstract String detalleParametros();
    public abstract String aLineaArchivo();
    public String descripcion() {
        return nombre + " | Tipo: " + tipo + " | Daño: " + daño + " | " + detalleParametros();
    }
}
