package pe.edu.olivardelsol.loteserver.model;

/**
 * Representa un lote de aceite de oliva extra virgen envasado.
 * Campos del certificado: productor, lote, variedad, acidez,
 * volumen y fecha de envasado.
 */
public class Lote {

    private String productor;     // Nombre del productor / fundo
    private String lote;          // Codigo de lote, ej: OLI-2026-00457
    private String variedad;      // Arbequina, Picual, Hojiblanca, Frantoio, Coratina
    private double acidez;        // % de acidez (extra virgen: <= 0.8)
    private double volumen;       // Litros envasados
    private String fechaEnvasado; // dd/MM/yyyy HH:mm:ss

    public Lote() {
    }

    public Lote(String productor, String lote, String variedad,
                double acidez, double volumen, String fechaEnvasado) {
        this.productor = productor;
        this.lote = lote;
        this.variedad = variedad;
        this.acidez = acidez;
        this.volumen = volumen;
        this.fechaEnvasado = fechaEnvasado;
    }

    public String getProductor() { return productor; }
    public void setProductor(String productor) { this.productor = productor; }

    public String getLote() { return lote; }
    public void setLote(String lote) { this.lote = lote; }

    public String getVariedad() { return variedad; }
    public void setVariedad(String variedad) { this.variedad = variedad; }

    public double getAcidez() { return acidez; }
    public void setAcidez(double acidez) { this.acidez = acidez; }

    public double getVolumen() { return volumen; }
    public void setVolumen(double volumen) { this.volumen = volumen; }

    public String getFechaEnvasado() { return fechaEnvasado; }
    public void setFechaEnvasado(String fechaEnvasado) { this.fechaEnvasado = fechaEnvasado; }

    @Override
    public String toString() {
        return "Lote{" +
                "productor='" + productor + '\'' +
                ", lote='" + lote + '\'' +
                ", variedad='" + variedad + '\'' +
                ", acidez=" + acidez +
                ", volumen=" + volumen +
                ", fechaEnvasado='" + fechaEnvasado + '\'' +
                '}';
    }
}
