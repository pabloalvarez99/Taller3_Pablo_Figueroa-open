package Taller3_PabloFigueroa;
public class HechizoTierra extends Hechizo {
    private int mejoraDefensa;
    public HechizoTierra(String nombre, int daño, int mejoraDefensa) {
        super(nombre, "Tierra", daño);
        this.mejoraDefensa = mejoraDefensa;
    }
    public int getMejoraDefensa() { return mejoraDefensa; }
    @Override
    public int calcularPuntaje() {
        return (getDaño() * mejoraDefensa) / 2;
    }
    @Override
    public String detalleParametros() {
        return "Defensa: " + mejoraDefensa;
    }
    @Override
    public String aLineaArchivo() {
        return getNombre() + ";Tierra;" + getDaño() + ";" + mejoraDefensa;
    }
}
