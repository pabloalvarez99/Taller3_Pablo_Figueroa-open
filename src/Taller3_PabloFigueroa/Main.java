// Pablo Figueroa - ITI

package Taller3_PabloFigueroa;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Sistema sistema = new Sistema();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws IOException {
        sistema.cargarHechizos();
        sistema.cargarMagos();
        System.out.println("Datos cargados.");
        menuPrincipal();
    }
    // menu inicial
    static void menuPrincipal() throws IOException {
        while (true) {
            System.out.println();
            System.out.println("Sistema de Magos y Hechizos");
            System.out.println("1) Panel Administrador");
            System.out.println("2) Panel Analista");
            System.out.println("3) Salir");
            System.out.print("Ingrese opción: ");
            int op = leerInt();
            if (op == 1) menuAdministrador();
            else if (op == 2) menuAnalista();
            else if (op == 3) { 
                System.out.println("Saliendo."); 
                return; 
            }
            else System.out.println("Opción inválida.");
        }
    }
    // panel admin 
    static void menuAdministrador() throws IOException {
        while (true) {
            System.out.println();
            System.out.println("Panel Administrador");
            System.out.println("1) Agregar Mago");
            System.out.println("2) Modificar Mago");
            System.out.println("3) Eliminar Mago");
            System.out.println("4) Agregar Hechizo");
            System.out.println("5) Modificar Hechizo");
            System.out.println("6) Eliminar Hechizo");
            System.out.println("7) Volver");
            System.out.print("Ingrese opción: ");
            int op = leerInt();
            switch (op) {
                case 1:
                    agregarMago();
                    break;
                case 2: 
                    modificarMago();
                    break;
                case 3: 
                    eliminarMago();
                    break;
                case 4: 
                    agregarHechizo();
                    break;
                case 5: 
                    modificarHechizo();
                    break;
                case 6: 
                    eliminarHechizo();
                    break;
                case 7: 
                    return;
                default: System.out.println("Opción inválida.");
            }
        }
    }
    static void agregarMago() throws IOException {
        System.out.print("Nombre del mago: ");
        String nombre = leerLinea();
        if (sistema.buscarMago(nombre) != null) {
            System.out.println("Mago ya existe.");
            return;
        }
        Mago mago = new Mago(nombre);
        System.out.println("Hechizos del mago (fin para terminar):");
        while (true) {
            System.out.print("Nombre del hechizo: ");
            String nombreH = leerLinea();
            if (nombreH.equals("fin")) break;
            Hechizo h = sistema.buscarHechizo(nombreH);
            if (h == null) {
                System.out.println("Hechizo no existe.");
            } else if (mago.tieneHechizo(nombreH)) {
                System.out.println("El mago ya tiene ese hechizo.");
            } else {
                mago.agregarHechizo(h);
                System.out.println("Hechizo agregado.");
            }
        }
        if (mago.getHechizos().isEmpty()) {
            System.out.println("El mago necesita al menos un hechizo.");
            return;
        }
        sistema.agregarMago(mago);
        sistema.guardarMagos();
        System.out.println("Mago agregado");
    }
    static void modificarMago() throws IOException {
        System.out.print("Nombre del mago a modificar: ");
        Mago mago = sistema.buscarMago(leerLinea());
        if (mago == null) { 
            System.out.println("Mago no existe."); 
            return; 
        }
        while (true) {
            System.out.println("\nModificando a " + mago.getNombre());
            System.out.println("1) Cambiar nombre");
            System.out.println("2) Agregar hechizo");
            System.out.println("3) Quitar hechizo");
            System.out.println("4) Volver");
            System.out.print("Ingrese opción: ");
            int op = leerInt();
            if (op == 1) {
                System.out.print("Nuevo nombre: ");
                mago.setNombre(leerLinea());
                sistema.guardarMagos();
                System.out.println("Nombre actualizado.");
            } else if (op == 2) {
                System.out.print("Nombre del hechizo a agregar: ");
                String nombreH = leerLinea();
                Hechizo h = sistema.buscarHechizo(nombreH);
                if (h == null) {
                    System.out.println("Hechizo no existe.");
                } else if (mago.tieneHechizo(nombreH)) {
                    System.out.println("El mago ya tiene ese hechizo.");
                } else {
                    mago.agregarHechizo(h);
                    sistema.guardarMagos();
                    System.out.println("Hechizo agregado.");
                }
            } else if (op == 3) {
                quitarHechizoDeMago(mago);
            } else if (op == 4) {
                return;
            } else {
                System.out.println("Opción inválida.");
            }
        }
    }
    static void quitarHechizoDeMago(Mago mago) throws IOException {
        ArrayList<Hechizo> rep = mago.getHechizos();
        if (rep.size() <= 1) {
            System.out.println("El mago necesita al menos un hechizo.");
            return;
        }
        for (int i = 0; i < rep.size(); i++) {
            System.out.println((i + 1) + ") " + rep.get(i).getNombre());
        }
        System.out.print("Número del hechizo a quitar: ");
        int indice = leerInt() - 1;
        if (indice < 0 || indice >= rep.size()) {
            System.out.println("Número inválido.");
            return;
        }
        mago.quitarHechizo(rep.get(indice));
        sistema.guardarMagos();
        System.out.println("Hechizo quitado.");
    }
    static void eliminarMago() throws IOException {
        System.out.print("Nombre del mago a eliminar: ");
        Mago mago = sistema.buscarMago(leerLinea());
        if (mago == null) { 
            System.out.println("Mago no existe."); 
            return; 
        }
        sistema.eliminarMago(mago);
        sistema.guardarMagos();
        System.out.println("Mago eliminado.");
    }

    static void agregarHechizo() throws IOException {
        System.out.print("Nombre del hechizo: ");
        String nombre = leerLinea();
        if (sistema.buscarHechizo(nombre) != null) {
            System.out.println("Hechizo ya existe.");
            return;
        }
        String tipo = leerTipo();
        System.out.print("Daño: ");
        int daño = leerInt();
        String extra = leerParametros(tipo);
        sistema.agregarHechizo(nombre, tipo, daño, extra);
        sistema.guardarHechizos();
        System.out.println("Hechizo agregado.");
    }
    static void modificarHechizo() throws IOException {
        System.out.print("Nombre del hechizo a modificar: ");
        Hechizo hechizo = sistema.buscarHechizo(leerLinea());
        if (hechizo == null) { 
            System.out.println("Hechizo no existe."); 
            return; 
        }
        System.out.println("Datos actuales: " + hechizo.descripcion());
        System.out.print("Nuevo nombre: ");
        String nuevoNombre = leerLinea();
        String nuevoTipo = leerTipo();
        System.out.print("Nuevo daño: ");
        int nuevoDaño = leerInt();
        String nuevoExtra = leerParametros(nuevoTipo);
        sistema.modificarHechizo(hechizo, nuevoNombre, nuevoTipo, nuevoDaño, nuevoExtra);
        sistema.guardarHechizos();
        sistema.guardarMagos();
        System.out.println("Hechizo modificado.");
    }
    static void eliminarHechizo() throws IOException {
        System.out.print("Nombre del hechizo a eliminar: ");
        Hechizo hechizo = sistema.buscarHechizo(leerLinea());
        if (hechizo == null) { 
            System.out.println("Hechizo no existe."); 
            return; 
        }
        sistema.eliminarHechizo(hechizo);
        sistema.guardarHechizos();
        sistema.guardarMagos();
        System.out.println("Hechizo eliminado.");
    }
    // menu analista
    static void menuAnalista() {
        while (true) {
            System.out.println();
            System.out.println("Panel Analista");
            System.out.println("1) Top 10 Mejores Hechizos");
            System.out.println("2) Top 3 Mejores Magos");
            System.out.println("3) Mostrar todos los Hechizos");
            System.out.println("4) Mostrar todos los Magos");
            System.out.println("5) Mostrar todos los Hechizos con puntaje");
            System.out.println("6) Mostrar todos los Magos con puntaje");
            System.out.println("7) Volver");
            System.out.print("Ingrese opción: ");
            int op = leerInt();
            switch (op) {
                case 1: topHechizos(); break;
                case 2: topMagos(); break;
                case 3: mostrarHechizos(false); break;
                case 4: mostrarMagos(false); break;
                case 5: mostrarHechizos(true); break;
                case 6: mostrarMagos(true); break;
                case 7: return;
                default: System.out.println("Opción inválida.");
            }
        }
    }
    static void topHechizos() {
        ArrayList<Hechizo> lista = sistema.hechizosOrdenadosPorPuntaje();
        System.out.println("Top 10 Mejores Hechizos");
        for (int i = 0; i < 10 && i < lista.size(); i++) {
            Hechizo h = lista.get(i);
            System.out.println((i + 1) + ") " + h.descripcion() + " | Puntaje: " + h.calcularPuntaje());
        }
    }
    static void topMagos() {
        ArrayList<Mago> lista = sistema.magosOrdenadosPorPuntaje();
        System.out.println("Top 3 Mejores Magos");
        for (int i = 0; i < 3 && i < lista.size(); i++) {
            Mago m = lista.get(i);
            System.out.println((i + 1) + ") " + m.getNombre() + " | Puntaje: " + m.calcularPuntaje());
        }
    }
    static void mostrarHechizos(boolean conPuntaje) {
        ArrayList<Hechizo> lista = sistema.getHechizos();
        System.out.println("Hechizos (" + lista.size() + ")");
        for (Hechizo h : lista) {
            String linea = h.descripcion();
            if (conPuntaje) 
                linea += " | Puntaje: " + h.calcularPuntaje();
            System.out.println(linea);
        }
    }
    static void mostrarMagos(boolean conPuntaje) {
        ArrayList<Mago> lista = sistema.getMagos();
        System.out.println("Magos (" + lista.size() + ")");
        for (Mago m : lista) {
            String linea = m.descripcion();
            if (conPuntaje) 
                linea += " | Puntaje: " + m.calcularPuntaje();
            System.out.println(linea);
        }
    }
    static String leerLinea() {
        return sc.nextLine().trim();
    }
    static int leerInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido, ingrese un número: ");
            }
        }
    }
    static String leerTipo() {
        while (true) {
            System.out.print("Tipo (Fuego/Tierra/Planta/Agua): ");
            String tipo = leerLinea();
            if (tipo.equals("Fuego") || tipo.equals("Tierra")|| tipo.equals("Planta") || tipo.equals("Agua")) {
                return tipo;
            }
            System.out.println("Tipo inválido.");
        }
    }
    static String leerParametros(String tipo) {
        switch (tipo) {
            case "Fuego":
                System.out.print("Duración de quemadura: ");
                return String.valueOf(leerInt());
            case "Tierra":
                System.out.print("Mejora de defensa: ");
                return String.valueOf(leerInt());
            case "Planta":
                System.out.print("Duración de stun: ");
                int stun = leerInt();
                System.out.print("Cantidad de plantas: ");
                return stun + "," + leerInt();
            default: // Agua
                System.out.print("Cantidad de heal: ");
                int heal = leerInt();
                System.out.print("Presión del agua: ");
                return heal + "," + leerInt();
        }
    }
}
