import java.util.Objects;

public class Estudiante extends Persona{
    private int edad;

    public Estudiante(String nombre, String correo, int edad) {
        super(nombre, correo);
        setEdad(edad);
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        try {
            if (edad <= 15 || edad >= 35) {
                throw new IllegalArgumentException("Error: edad invalida.");
            }
            this.edad = edad;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String obtenerRol() {
        return "Estudiante";
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Estudiante that = (Estudiante) o;
        return Objects.equals(getCorreo(), that.getCorreo());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getCorreo());
    }

    @Override
    public String toString() {
        return super.toString() + ", Edad: " + edad;
    }
}
