package org.example;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class DetalleHistoriaClinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_detalle_historia_clinica;

    private LocalDate fecha_atencion;
    private String sintoma;
    private String diagnostico;
    private String observacion;

    @ManyToOne
    @JoinColumn(name = "id_historia_clinica") // FK hacia historia_clinica
    private HistoriaClinica historiaClinica;

    public DetalleHistoriaClinica(LocalDate fecha_atencion, String sintoma, String diagnostico, String observacion) {
        this.fecha_atencion = fecha_atencion;
        this.sintoma = sintoma;
        this.diagnostico = diagnostico;
        this.observacion = observacion;
    }

    public LocalDate getFecha_atencion() {
        return fecha_atencion;
    }

    public void setFecha_atencion(LocalDate fecha_atencion) {
        this.fecha_atencion = fecha_atencion;
    }

    public String getSintoma() {
        return sintoma;
    }

    public void setSintoma(String sintoma) {
        this.sintoma = sintoma;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public HistoriaClinica getHistoriaClinica() {
        return historiaClinica;
    }

    public void setHistoriaClinica(HistoriaClinica historiaClinica) {
        this.historiaClinica = historiaClinica;
    }
}
