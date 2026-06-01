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
        try{
            if (!correo.contains("@") && !(correo.contains(".com") || correo.contains(".edu"))) {
                throw new IllegalArgumentException("Error: correo invalido.");
            }
            this.correo = correo;

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Correo: " + correo;
    }
}
