package Taller3_PabloFigueroa;
public class HechizoFuego extends Hechizo {
    private int duracionQuemadura;
    public HechizoFuego(String nombre, int daño, int duracionQuemadura) {
        super(nombre, "Fuego", daño);
        this.duracionQuemadura = duracionQuemadura;
    }
    public int getDuracionQuemadura() { return duracionQuemadura; }
    @Override
    public int calcularPuntaje() {
        return getDaño() * duracionQuemadura;
    }
    @Override
    public String detalleParametros() {
        return "Quemadura: " + duracionQuemadura;
    }
    @Override
    public String aLineaArchivo() {
        return getNombre() + ";Fuego;" + getDaño() + ";" + duracionQuemadura;
    }
}
