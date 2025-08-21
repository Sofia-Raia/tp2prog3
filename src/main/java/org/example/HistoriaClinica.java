package org.example;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class HistoriaClinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_historia_clinica;

    private int numero;
    private LocalDate fecha_alta;

    @OneToOne
    @JoinColumn(name = "id_paciente") // FK hacia paciente
    private Paciente paciente;

    @OneToMany(mappedBy = "historiaClinica")// Relación 1:N con DetalleHistoriaClinica
    private Set<DetalleHistoriaClinica> detalles = new LinkedHashSet<>();

    public HistoriaClinica(int numero, LocalDate fecha_alta) {
        this.numero = numero;
        this.fecha_alta = fecha_alta;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public LocalDate getFecha_alta() {
        return fecha_alta;
    }

    public void setFecha_alta(LocalDate fecha_alta) {
        this.fecha_alta = fecha_alta;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Set<DetalleHistoriaClinica> getDetalles() {
        return detalles;
    }

    public void setDetalles(Set<DetalleHistoriaClinica> detalles) {
        this.detalles = detalles;
    }

    /////////////////////////////////////////////////////////////////////
    public void agregarDetalle(DetalleHistoriaClinica detalle) {
        detalles.add(detalle);
        detalle.setHistoriaClinica(this);
    }

    public void quitarDetalle(DetalleHistoriaClinica detalle) {
        detalles.remove(detalle);
        detalle.setHistoriaClinica(null);
    }
}
