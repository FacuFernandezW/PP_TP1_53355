import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Actividad {
    private int id;
    private String titulo;
    private int cupoMaximo;
    private List<Inscripcion> inscripciones;

    public static final int CUPO_MINIMO;

    static {
        CUPO_MINIMO = 5;
        System.out.println("Inicializador estático: se cargó la clase Actividad.");
    }

    public Actividad(int id, String titulo, int cupo) {
        this.id = id;
        this.titulo = titulo;
        this.cupoMaximo = (cupo > CUPO_MINIMO) ? cupo : CUPO_MINIMO;
        this.inscripciones = new ArrayList<>();
    }

    // --- Getters y Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.isBlank()) {
            this.titulo = titulo;
        }
    }

    public int getCupoMaximo() { return cupoMaximo; }
    public void setCupoMaximo(int cupo) {
        this.cupoMaximo = (cupo > CUPO_MINIMO) ? cupo : CUPO_MINIMO;
    }

    public List<Inscripcion> getInscripciones() { return inscripciones; }

    // --- Método FINAL (no puede ser redefinido por las subclases) ---
    public final void mostrarIdentificacion() {
        // Aquí se evidencia el polimorfismo: getTipo() se resuelve en tiempo de ejecución
        System.out.println("- " + getTipo() + ": " + titulo + " (id=" + id + ")" + " - Cupo máximo: " + cupoMaximo);
    }

    // --- Métodos ABTRACTOS (las subclases están OBLIGADAS a implementarlos) ---
    public abstract double calcularCostoMateriales();
    public abstract String getTipo();

    // --- Método para inscribir un estudiante ---
    public Inscripcion inscribir(Estudiante estudiante) {
        // Nota: La validación de cupo se agregará en el TP2, por ahora inscribimos sin control.
        Inscripcion inscripcion = new Inscripcion(this, estudiante, LocalDate.now(), "REGISTRADA");
        inscripciones.add(inscripcion);
        return inscripcion;
    }

    public void mostrarInscripciones() {
        if (inscripciones.isEmpty()) {
            System.out.println("  Sin inscripciones registradas.");
            return;
        }
        System.out.println("   Inscripciones registradas:");
        for (Inscripcion inscripcion : inscripciones) {
            System.out.println("   " + inscripcion.getFecha() + " - " + inscripcion.getEstado() + " - " + inscripcion.getEstudiante().getNombre() + " (Legajo: " + inscripcion.getEstudiante().getLegajo() + ")");
        }
    }
}