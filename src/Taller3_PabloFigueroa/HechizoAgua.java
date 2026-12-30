package Taller3_PabloFigueroa;
public class HechizoAgua extends Hechizo {
    private int cantidadHeal;
    private int presionAgua;
    public HechizoAgua(String nombre, int daño, int cantidadHeal, int presionAgua) {
        super(nombre, "Agua", daño);
        this.cantidadHeal = cantidadHeal;
        this.presionAgua = presionAgua;
    }
    public int getCantidadHeal() { return cantidadHeal; }
    public int getPresionAgua() { return presionAgua; }
    @Override
    public int calcularPuntaje() {
        return (getDaño() + cantidadHeal + presionAgua) * 2;
    }
    @Override
    public String detalleParametros() {
        return "Heal: " + cantidadHeal + ", Presión: " + presionAgua;
    }
    @Override
    public String aLineaArchivo() {
        return getNombre() + ";Agua;" + getDaño() + ";" + cantidadHeal + "," + presionAgua;
    }
}
