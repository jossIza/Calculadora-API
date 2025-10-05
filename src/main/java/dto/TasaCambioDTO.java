package dto;

public class TasaCambioDTO {
    private Double montousd; // Asumiendo este nombre para el monto de entrada
    private Double resultado;

    // --- Getters y Setters

    public Double getMontousd() {
        return montousd;
    }

    public void setMontousd(Double montousd) {
        this.montousd = montousd;
    }

    public Double getResultado() {
        return resultado;
    }

    public void setResultado(Double resultado) {
        this.resultado = resultado;
    }
}