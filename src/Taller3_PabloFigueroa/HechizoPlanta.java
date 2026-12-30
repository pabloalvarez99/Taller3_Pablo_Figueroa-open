package Taller3_PabloFigueroa;
public class HechizoPlanta extends Hechizo {
    private int duracionStun;
    private int cantPlantas;
    public HechizoPlanta(String nombre, int daño, int duracionStun, int cantPlantas) {
        super(nombre, "Planta", daño);
        this.duracionStun = duracionStun;
        this.cantPlantas = cantPlantas;
    }
    public int getDuracionStun() { return duracionStun; }
    public int getCantPlantas() { return cantPlantas; }
    @Override
    public int calcularPuntaje() {
        return getDaño() + (duracionStun * cantPlantas);
    }
    @Override
    public String detalleParametros() {
        return "Stun: " + duracionStun + ", Plantas: " + cantPlantas;
    }
    @Override
    public String aLineaArchivo() {
        return getNombre() + ";Planta;" + getDaño() + ";" + duracionStun + "," + cantPlantas;
    }
}
