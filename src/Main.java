import javax.swing.JOptionPane;
import java.util.ArrayList;


class Estudiante {
    String nombre;

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}


public class Main {


    static ArrayList<Estudiante> listaClase = new ArrayList<>();

    public static void main(String[] args) {
        int opcion;
        do {
            opcion = mostrarMenu();
            switch (opcion) {
                case 1 -> agregarEstudiante();
                case 2 -> verEstudiantes();
                case 0 -> salir();
                default -> JOptionPane.showMessageDialog(null, "Opción no válida");
            }
        } while (opcion != 0);
    }

    public static int mostrarMenu() {
        try {
            String menu = "--- MENÚ DE CLASE ---\n" +
                    "1. Agregar Estudiante\n" +
                    "2. Ver Estudiantes\n" +
                    "0. Salir\n" +
                    "Seleccione una opción:";
            String res = JOptionPane.showInputDialog(menu);
            return (res == null) ? 0 : Integer.parseInt(res);
        } catch (NumberFormatException e) {
            return -1; // Si el usuario escribe letras en vez de números
        }
    }

    public static void agregarEstudiante() {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del estudiante:");
        if (nombre != null && !nombre.trim().isEmpty()) {
            // .add() es el método de ArrayList para insertar
            listaClase.add(new Estudiante(nombre));
            JOptionPane.showMessageDialog(null, "¡" + nombre + " agregado!");
        }
    }

    public static void verEstudiantes() {
        if (listaClase.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay nadie en la lista.");
        } else {
            String listado = "Listado de Clase:\n";
            for (int i = 0; i < listaClase.size(); i++) {
                // .get(i) obtiene el elemento en esa posición
                listado += (i + 1) + ". " + listaClase.get(i) + "\n";
            }
            JOptionPane.showMessageDialog(null, listado);
        }
    }

    public static void salir() {
        JOptionPane.showMessageDialog(null, "Cerrando sistema...");
    }
}