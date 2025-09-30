package Laboral;

public class Empleado extends Persona {

    //ATRIBUTOS
    private int categoria;
    public int anyos;

    //CONSTRUCTORES
    public Empleado(String nombre, String dni, char sexo) {
        super(nombre, dni, sexo);
        this.categoria = 1;
        this.anyos = 0;
    }

    public Empleado(String nombre, String dni, char sexo, int categoria, int anyos) {
        super(nombre, dni, sexo);
        if (categoria < 1 || categoria > 10) {
            throw new DatosNoCorrectosException();
        }
        if (anyos < 0) {
            throw new DatosNoCorrectosException();
        }
        this.categoria = categoria;
        this.anyos = anyos;
    }

    public void setCategoria(int e) {
        this.categoria = e;
    }

    public int getCategoria() {
        return categoria;
    }

    public int getAnyos() {
        return anyos;
    }

    public void incrAnyo() {
        anyos++;
    }

    public String imprime() {
        return "Empleado{" +
                "sexo=" + sexo +
                ", dni='" + dni + '\'' +
                ", nombre='" + nombre + '\'' +
                ", anyos=" + anyos +
                ", categoria=" + categoria +
                '}';
    }

}

