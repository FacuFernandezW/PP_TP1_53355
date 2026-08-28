public class Charla extends Actividad {
    private String disertante;

    public Charla(int id, String titulo, String disertante, int cupo) {
        super(id, titulo, cupo);
        this.disertante = disertante;
    }

    // --- Implementación de métodos abstractos ---
    @Override
    public double calcularCostoMateriales() {
        // Las charlas son gratuitas
        return 0.0;
    }

    @Override
    public String getTipo() {
        // Devuelve el nombre simple de la clase (Charla)
        return this.getClass().getSimpleName();
    }

    // --- Getter y Setter específico ---
    public String getDisertante() { return disertante; }
    public void setDisertante(String disertante) {
        if (disertante != null && !disertante.isBlank()) {
            this.disertante = disertante;
        }
    }
}