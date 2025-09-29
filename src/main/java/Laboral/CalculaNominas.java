package Laboral;

import java.io.*;
import java.sql.*;
import java.util.*;

public class CalculaNominas {

    public static void main(String[] args) {

        Empleado j = new Empleado("James Gosling", "53000053G", 'M', 4, 7);

        Empleado a = new Empleado("Ada Lovelace", "32000031R", 'F');

        escribe(j, a);
        a.setCategoria(9);
        j.incrAnyo();

        //Implementamos un método para crear el txt
        empleadosTxt("Empleados.txt", j, a);

        //Implementamos NominaService para el método altaEmpleado del punto 3
        NominaService s = new NominaService();

        s.altaEmpleado("Ada Lovelace", "32000031R", 'F');

        s.altaEmpleado("James Gosling", "53000053G", 'M', 4, 7);

        Backup.exportarEmpleadosTxt("Empleados_backup.txt");

        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion();
            ejecutaOpcion(opcion);
        } while (opcion != 0);
        System.out.println("Saliendo del programa");

    }

    private static void mostrarMenu() {
        System.out.println("\n------------- MENÚ NÓMINAS --------------");
        System.out.println("0. Salir");
        System.out.println("1. Mostrar todos los empleados");
        System.out.println("2. Mostrar salario por DNI");
        System.out.println("3. Modificar empleado (5.3)");
        System.out.println("4. Recalcular sueldo de un empleado");
        System.out.println("5. Recalcular sueldos de todos");
        System.out.println("6. Copia de seguridad");
    }

    private static int leerOpcion() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Introduzca opción: ");
            String s = sc.nextLine().trim();
            try {
                int op = Integer.parseInt(s);
                if (op < 0 || op > 6) {
                    System.out.println("Opción fuera de rango (0-6).");
                    continue;
                }
                return op;
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número válido.");
            }
        }
    }

    private static void ejecutaOpcion(int opcion) {
        try {
            switch (opcion) {
                case 0 -> {
                    /* salir */ }
                case 1 ->
                    opcionMostrarTodos();
                case 2 ->
                    opcionMostrarSueldoPorDni();
                case 3 ->
                    opcionModificarEmpleado();
                case 4 ->
                    opcionRecalcularUno();
                case 5 ->
                    opcionRecalcularTodos();
                case 6 ->
                    opcionBackup();
                default ->
                    System.out.println("\nOpción incorrecta");
            }
        } catch (DatosNoCorrectosException e) {
            System.out.println("Datos no correctos");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void opcionMostrarTodos() throws Exception {
        var dao = new EmpleadoDAO();
        var lista = dao.findAll();
        if (lista.isEmpty()) {
            System.out.println("No hay empleados en la base de datos.");
            return;
        }
        for (Empleado e : lista) {
            e.imprime();
        }
    }

    private static void opcionMostrarSueldoPorDni() throws Exception {
        String dni = leerNoVacio("DNI: ");
        Optional<Integer> sueldo = findSueldo(dni);
        System.out.println(sueldo.isPresent() ? ("Sueldo: " + sueldo.get())
                : "No existe nómina para ese DNI.");
    }

    private static Optional<Integer> findSueldo(String dni) throws Exception {
        try (Connection c = BaseDatos.get(); PreparedStatement ps = c.prepareStatement("SELECT sueldo FROM nominas WHERE dni=?")) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(rs.getInt(1)) : Optional.empty();
            }
        }
    }

    
    private static void opcionModificarEmpleado() throws Exception {
        var empDAO = new EmpleadoDAO();
        var nomDAO = new NominaDAO();

        String dni = leerNoVacio("DNI del empleado a modificar: ");
        var opt = empDAO.findByDni(dni); // asegúrate de tener este método
        if (opt.isEmpty()) {
            System.out.println("No existe ese DNI.");
            return;
        }
        Empleado e = opt.get();

        System.out.println("\n== Valores actuales ==");
        e.imprime();

        String nombre = leerOpcional("Nuevo nombre (enter = mantener): ");
        if (!nombre.isBlank()) {
            e.nombre = nombre;
        }

        String sx = leerOpcional("Nuevo sexo (M/F, enter = mantener): ");
        if (!sx.isBlank()) {
            e.sexo = sx.toUpperCase().charAt(0);
        }

        String scategoria = leerOpcional("Nueva categoría (1-10, enter = mantener): ");
        if (!scategoria.isBlank()) {
            e.setCategoria(Integer.parseInt(scategoria));
        }

        String sanyos = leerOpcional("Nuevos años (>=0, enter = mantener): ");
        if (!sanyos.isBlank()) {
            e.anyos = Integer.parseInt(sanyos);
        }

        empDAO.actualizar(e);
        nomDAO.guardar(e.dni, Nomina.sueldo(e));
        System.out.println("Empleado actualizado. Sueldo recalculado.");
    }

    private static void opcionRecalcularUno() throws Exception {
        var empDAO = new EmpleadoDAO();
        var nomDAO = new NominaDAO();

        String dni = leerNoVacio("DNI: ");
        var opt = empDAO.findByDni(dni);
        if (opt.isEmpty()) {
            System.out.println("No existe ese DNI.");
            return;
        }

        Empleado e = opt.get();
        nomDAO.guardar(dni, Nomina.sueldo(e));
        System.out.println("Sueldo recalculado.");
    }

    private static void opcionRecalcularTodos() throws Exception {
        var empDAO = new EmpleadoDAO();
        var nomDAO = new NominaDAO();

        var lista = empDAO.findAll();
        for (Empleado e : lista) {
            nomDAO.guardar(e.dni, Nomina.sueldo(e));
        }
        System.out.println("Sueldos recalculados para todos.");
    }

    private static void opcionBackup() {
        Backup.exportarEmpleadosTxt("Empleados_backup.txt");
        System.out.println("Backup completado.");
    }

    private static String leerNoVacio(String prompt) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isBlank()) {
                return s;
            }
            System.out.println("No puede estar vacío.");
        }
    }

    private static String leerOpcional(String prompt) {
        Scanner sc = new Scanner(System.in);
        System.out.print(prompt);
        return sc.nextLine();
    }

    private static void escribe(Empleado james, Empleado ada) {
        james.imprime();
        System.out.println("El sueldo de James es: " + Nomina.sueldo(james));
        ada.imprime();
        System.out.println("El sueldo de Ada es: " + Nomina.sueldo(ada));
    }

    private static void empleadosTxt(String ruta, Empleado... empleados) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            for (Empleado e : empleados) {
                bw.write(e.nombre + ";" + e.dni + ";" + e.sexo + ";" + e.getCategoria() + ";" + e.anyos);
                bw.newLine();
            }
            System.out.println("Guardado");
        } catch (IOException exception) {
            System.out.println("Error " + exception.getMessage());
        }
    }
}
