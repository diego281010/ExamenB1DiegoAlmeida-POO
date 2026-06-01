public abstract class Persona {
    private String nombre;
    private String correo;
    public Persona(String nombre, String correo) {
        this.nombre = nombre;
        setCorreo(correo);
    }

    public String getNombre() {
        return nombre;
    }

    public abstract String obtenerRol();

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (!correo.contains("@") && !(correo.contains(".com") || correo.contains(".edu"))) {
            System.out.println("Error: correo invalido.");
            return;
        }
        this.correo = correo;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Correo: " + correo;
    }
}
