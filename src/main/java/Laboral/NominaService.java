package Laboral;

import java.sql.SQLException;

public class NominaService {

    private final EmpleadoDAO empDAO = new EmpleadoDAO();
    private final NominaDAO nomDAO = new NominaDAO();

    
    public void altaEmpleado(Empleado e) {
        try {
            empDAO.insertar(e);
            nomDAO.guardar(e.dni, Nomina.sueldo(e)); 
        } catch (DatosNoCorrectosException ex) {
            System.out.println("Datos no correctos");
        } catch (SQLException ex) {
            System.out.println("Error altaEmpleado: " + ex.getMessage());
        }
    }


    public void altaEmpleado(String nombre, String dni, char sexo, int categoria, int anyos) {
        altaEmpleado(new Empleado(nombre, dni, sexo, categoria, anyos));
    }

   
    public void altaEmpleado(String nombre, String dni, char sexo) {
        altaEmpleado(new Empleado(nombre, dni, sexo));
    }
}
