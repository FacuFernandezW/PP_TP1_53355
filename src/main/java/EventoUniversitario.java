import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class EventoUniversitario {
    private final String Id;
    private String titulo;
    private double costoBase;
    private boolean gratuito;

    /* Clases relacionadas */
    private Sala sala;
    private List<Actividad> actividades; // Ahora es una lista de la superclase abstracta

    /* Variables de clase */
    private static int cantidadEventos;

    /* Inicializador estático */
    static {
        cantidadEventos = 0;
        System.out.println("Inicializador estático: se cargó la clase EventoUniversitario.");
    }

    public EventoUniversitario(String id, String nombre, double costo, boolean esGratuito) {
        this.Id = id;
        setTitulo(nombre);
        this.gratuito = esGratuito;
        this.costoBase = gratuito ? 0 : costo;
        cantidadEventos++;
        this.actividades = new ArrayList<>();
    }

    public EventoUniversitario(EventoUniversitario otroEvento) {
        this(otroEvento.Id + "-COPIA", otroEvento.titulo, otroEvento.costoBase, otroEvento.gratuito);
    }

    // --- Getters y Setters ---
    public String getId() { return Id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            this.titulo = nombre;
        }
    }
    public Sala getSala() { return sala; }
    public List<Actividad> getActividades() {
        return Collections.unmodifiableList(actividades);
    }
    public static int getCantidadEventos() { return cantidadEventos; }

    public void asignarSala(Sala sala) {
        this.sala = sala;
    }

    // --- MÉTODO MODIFICADO: Ahora recibe el tipo de actividad ---
    public void crearActividad(int id, String titulo, int cupo, String tipoActividad) {
        Scanner scanner = new Scanner(System.in);
        Actividad nuevaActividad = null;

        switch (tipoActividad.toLowerCase()) {
            case "charla":
                System.out.print("Ingrese el nombre del disertante para la charla \"" + titulo + "\": ");
                String disertante = scanner.nextLine();
                nuevaActividad = new Charla(id, titulo, disertante, cupo);
                break;
            case "taller":
                System.out.print("¿Requiere notebook para el taller \"" + titulo + "\"? (S/N): ");
                String respuesta = scanner.nextLine().trim().toLowerCase();
                boolean requiereNotebook = respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
                nuevaActividad = new Taller(id, titulo, requiereNotebook, cupo);
                break;
            default:
                System.out.println("Error: Tipo de actividad no reconocido. No se creará la actividad.");
                return;
        }

        if (nuevaActividad != null) {
            this.actividades.add(nuevaActividad);
            System.out.println("Actividad creada exitosamente.");
        }
    }

    // --- MÉTODO MODIFICADO: Costo estimado con polimorfismo ---
    public double calcularCostoEstimado() {
        if (this.gratuito) {
            return 0.0;
        }

        double costoTotal = costoBase;
        for (Actividad actividad : actividades) {
            // --- LIGADO DINÁMICO: Se ejecuta calcularCostoMateriales() de la subclase real ---
            costoTotal += actividad.calcularCostoMateriales();
        }
        return costoTotal * 1.21; // 21% de impuestos
    }

    // --- MÉTODO MODIFICADO: Ahora usa mostrarIdentificacion() polimórfico ---
    public void mostrarDatos() {
        System.out.println("===================================================================================");
        System.out.println("Evento codigo=" + Id);
        System.out.println("Título=" + titulo);
        System.out.println("Costo Estimado Total=" + this.calcularCostoEstimado());
        System.out.println("Sala asignada: " + (sala != null ? sala.getNombre() : "Sin sala") + "\n");
        System.out.println("Actividades:");
        System.out.println("____________");
        for (Actividad actividad : actividades) {
            // --- POLIMORFISMO: Se ejecuta la versión correcta de mostrarIdentificacion() ---
            actividad.mostrarIdentificacion();
            actividad.mostrarInscripciones();
        }
        System.out.println("=====================================================================================");
    }
}