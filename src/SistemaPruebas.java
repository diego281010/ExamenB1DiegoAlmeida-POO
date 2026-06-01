import java.util.HashSet;
import java.util.Objects;
import java.util.Scanner;

public class SistemaPruebas {
    public static void main(String[] args) {
        HashSet<Estudiante> estudiantes = new HashSet<>();
        Curso curso = new Curso("EduPlus");
        Scanner sc = new Scanner(System.in);

        int opcion;
        do {
            System.out.println("===SISTEMA ACADEMICO===");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Buscar estudiante por correo");
            System.out.println("3. Registrar nota");
            System.out.println("4. Actualizar nota");
            System.out.println("5. Eliminar nota");
            System.out.println("6. Mostrar promedio del curso");
            System.out.println("7. Mostrar el correo del estudiante con la nota mas alta");
            System.out.println("8. Mostrar estudiantes registrados");
            System.out.println("9. Salir");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    // registro estudiante
                    try {
                        System.out.println("Nombre del estudiante: ");
                        String nombre = sc.nextLine();

                        System.out.println("Correo del estudiante: ");
                        String correo = sc.nextLine();

                        System.out.println("Edad del estudiante: ");
                        int edad = sc.nextInt();
                        sc.nextLine();
                        Estudiante e = new Estudiante(nombre, correo, edad);
                        estudiantes.add(e);
                        e.obtenerRol();

                    } catch (NumberFormatException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    // busqueda estudiante en hashmap
                    System.out.println("Correo del estudiante: ");
                    String correo = sc.nextLine();
                    boolean estudianteEncontrado = false;

                    for (Estudiante estudiante : estudiantes) {
                        if (Objects.equals(estudiante.getCorreo(), correo)) {
                            System.out.println("Estudiante encontrado.");
                            System.out.println("Nombre: " + estudiante.getNombre());
                            System.out.println("Correo: " + estudiante.getCorreo());
                            System.out.println("Edad: " + estudiante.getEdad());
                            estudianteEncontrado = true;
                            break;
                        }
                    }

                    if (!estudianteEncontrado) {
                        System.out.println("Estudiante no encontrado");
                    }
                    break;

                case 3:
                    // registrar nota en hashmap
                    System.out.println("Correo del estudiante: ");
                    correo = sc.nextLine();

                    System.out.println("Nota del estudiante: ");
                    double nota = sc.nextDouble();
                    sc.nextLine();
                    curso.registrarNota(correo, nota);
                    break;

                case 4:
                    // actualizar nota en hashmap
                    System.out.println("Correo del estudiante: ");
                    correo = sc.nextLine();

                    System.out.println("Nota nueva del estudiante: ");
                    nota = sc.nextDouble();
                    sc.nextLine();
                    curso.actualizarNota(correo, nota);
                    break;

                case 5:
                    // eliminar nota en hashmap
                    System.out.println("Correo del estudiante a eliminar la nota: ");
                    correo = sc.nextLine();

                    curso.eliminarNota(correo);
                    break;

                case 6:
                    // mostrar promedio
                    System.out.println("Promedio del curso: " + curso.promedioCurso());
                    break;

                case 7:
                    // mostrar nota mas alta
                    System.out.println("Correo de la nota mas alta: " + curso.mejorEstudiante());
                    System.out.println("Nota: " + curso.notaMasALta());
                    break;

                case 8:
                    // estudiantes registrados
                    if (estudiantes.isEmpty()) {
                        System.out.println("No existen datos registrados");
                    }
                    for (Estudiante e : estudiantes) {
                        System.out.println("Estudiantes: ");
                        System.out.println("Nombre: " + e.getNombre());
                        System.out.println("Correo: " + e.getCorreo());
                        System.out.println("Edad: " + e.getEdad());
                        System.out.println("====================================");
                    }
                    break;

                case 9:
                    System.out.println("Cerrando...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

        } while (opcion != 9);
    }
}
