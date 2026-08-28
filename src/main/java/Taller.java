public class Taller extends Actividad {
    private boolean requiereNotebook;

    public Taller(int id, String titulo, boolean requiereNotebook, int cupo) {
        super(id, titulo, cupo);
        this.requiereNotebook = requiereNotebook;
    }

    // --- Implementación de métodos abstractos ---
    @Override
    public double calcularCostoMateriales() {
        if (requiereNotebook) {
            return 5000.0;
        } else {
            return 2000.0;
        }
    }

    @Override
    public String getTipo() {
        // Devuelve el nombre simple de la clase (Taller)
        return this.getClass().getSimpleName();
    }

    // --- Getter y Setter específico ---
    public boolean isRequiereNotebook() { return requiereNotebook; }
    public void setRequiereNotebook(boolean requiereNotebook) { this.requiereNotebook = requiereNotebook; }
}