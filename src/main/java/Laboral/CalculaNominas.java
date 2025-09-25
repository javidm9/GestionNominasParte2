package Laboral;

public class CalculaNominas {


    public static void main(String[] args) {

        Empleado j = new Empleado("James Gosling", "53000053G", 'M', 4, 7);


        Empleado a = new Empleado("Ada Lovelace", "32000031R", 'F');

        escribe(j, a);
        a.setCategoria(9);
        j.incrAnyo();

    }

    private static void escribe(Empleado james, Empleado ada) {
        james.imprime();
        System.out.println("El sueldo de James es: " + Nomina.sueldo(james));

        ada.imprime();
        System.out.println("El sueldo de Ada es: " + Nomina.sueldo(ada));
    }


}

