import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Curso implements Crud{
    private String nombreCurso;
    private Map<String, Double> calificaciones = new HashMap<>();

    public Curso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    @Override
    public void registrarNota(String correo, double nota) {
        try {
            if (nota < 0 || nota > 20) {
                throw new IllegalArgumentException("Error: nota invalida (fuera de rango).");
            }
            calificaciones.put(correo, nota);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void actualizarNota(String correo, double nuevaNota) {
        if (nuevaNota <= 0 || nuevaNota >= 20) {
            System.out.println("Error: nota invalida (fuera de rango).");
            return;
        }
        if (calificaciones.containsKey(correo)) {
            double notaVieja = calificaciones.get(correo);
            calificaciones.replace(correo, notaVieja, nuevaNota);
        } else {
            System.out.println("Correo no encontrado.");
        }
    }

    @Override
    public void eliminarNota(String correo) {
        if (calificaciones.containsKey(correo)) {
            calificaciones.remove(correo);
        } else {
            System.out.println("correo no encontrado.");
        }
    }

    @Override
    public double promedioCurso() {
        double suma = 0;
        double promedio = 0;
        for(Map.Entry<String, Double> calificacion : calificaciones.entrySet()) {
            suma += calificacion.getValue();
            promedio = suma / calificaciones.size();
        }
        return promedio;
    }

    @Override
    public String mejorEstudiante() {
        double notaMax = 0;
        String correo = "";
        for (Map.Entry<String, Double> calificacion : calificaciones.entrySet()) {
            if (notaMax < calificacion.getValue()) {
                notaMax = calificacion.getValue();
                correo = calificacion.getKey();
            }
        }
        return correo;
    }

    @Override
    public double notaMasALta() {
        double notaMax = 0;
        for (Map.Entry<String, Double> calificacion : calificaciones.entrySet()) {
            if (notaMax < calificacion.getValue()) {
                notaMax = calificacion.getValue();
            }
        }
        return notaMax;
    }
}
