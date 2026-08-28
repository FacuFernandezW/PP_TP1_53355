import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;
        int id = 1;

        // 1. Registrar Estudiantes
        List<Estudiante> estudiantes = new ArrayList<>();
        System.out.println("REGISTRO DE ESTUDIANTES: ");
        System.out.println("======================");
        while (continuar) {
            System.out.print("Ingrese legajo del estudiante: ");
            String legajo = scanner.nextLine();
            System.out.print("Ingrese nombre y apellido del estudiante: ");
            String apenomb = scanner.nextLine();
            estudiantes.add(new Estudiante(legajo, apenomb));
            System.out.print("¿Desea crear otro estudiante? (S/N): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            continuar = (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí"));
        }

        // 2. Registrar Eventos
        System.out.println("\n\nREGISTRO DE EVENTOS: ");
        System.out.println("====================");
        continuar = true;
        while (continuar) {
            // Datos del evento
            System.out.print("Ingrese un título para el evento: ");
            String titulo = scanner.nextLine();
            System.out.print("Ingrese el costo base: ");
            double costoBase = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("¿El evento tendrá costo para los participantes? (S/N): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            boolean esGratuito = !(respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí"));

            // Crear evento
            EventoUniversitario evento = new EventoUniversitario("EVT-" + id, titulo, costoBase, esGratuito);

            // Asignar Sala
            System.out.print("Ingrese el nombre de la sala donde se realizará el evento: ");
            String nombreSala = scanner.nextLine();
            Sala sala = new Sala(id, nombreSala);
            evento.asignarSala(sala);

            // 3. Crear Actividades (Ahora con selección de tipo)
            System.out.println("\n\nREGISTRO DE ACTIVIDADES PARA EL EVENTO " + evento.getTitulo());
            System.out.println("================================================================");
            int idActividad = 1;
            boolean continuarActividades = true;
            while (continuarActividades) {
                System.out.print("Ingrese el título de la actividad: ");
                String tituloActividad = scanner.nextLine();

                System.out.print("Ingrese el tipo de actividad (Charla/Taller): ");
                String tipoActividad = scanner.nextLine();

                System.out.print("Ingrese el cupo máximo de estudiantes admitidos: ");
                int cupo = scanner.nextInt();
                scanner.nextLine();

                // --- LLAMADA AL NUEVO MÉTODO CON EL TIPO ---
                evento.crearActividad(idActividad, tituloActividad, cupo, tipoActividad);

                System.out.print("¿Desea crear otra actividad para el evento " + evento.getTitulo() + "? (S/N): ");
                respuesta = scanner.nextLine().trim().toLowerCase();
                continuarActividades = (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí"));
                idActividad++;
            }

            // 4. Inscribir estudiantes
            System.out.println("\n\nINSCRIPCION DE ESTUDIANTES EN ACTIVIDADES DEL EVENTO " + evento.getTitulo());
            System.out.println("===============================================================================");
            boolean continuarInscripciones = true;
            while (continuarInscripciones) {
                System.out.print("Ingrese legajo del estudiante a inscribir: ");
                String legajo = scanner.nextLine();
                System.out.print("Ingrese ID de la Actividad: ");
                int idActividadInscripcion = scanner.nextInt();
                scanner.nextLine();

                for (Estudiante estudiante : estudiantes) {
                    if (estudiante.getLegajo().equals(legajo)) {
                        // Ojo con el índice: las actividades están en una lista empezando en 0
                        evento.getActividades().get(idActividadInscripcion - 1).inscribir(estudiante);
                    }
                }

                System.out.print("¿Desea generar otra inscripción? (S/N): ");
                respuesta = scanner.nextLine().trim().toLowerCase();
                continuarInscripciones = (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí"));
            }

            // 5. Mostrar datos del evento
            System.out.println("\n\n DATOS DEL EVENTO");
            evento.mostrarDatos();

            // 6. Preguntar por otro evento
            System.out.print("\n\n¿Desea crear otro evento? (S/N): ");
            respuesta = scanner.nextLine().trim().toLowerCase();
            continuar = (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí"));
            id++;
        }

        // Mostrar total de eventos creados
        System.out.println("\n\nTOTAL DE EVENTOS CREADOS: " + EventoUniversitario.getCantidadEventos());
        scanner.close();
    }
}