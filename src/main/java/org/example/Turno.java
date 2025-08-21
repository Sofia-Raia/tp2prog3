package org.example;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
public class Turno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_turno;

    private LocalDate fecha;
    private int hora;
    private int minuto;

    @ManyToOne
    @JoinColumn(name = "id_medico")  // clave foránea en la tabla turno
    private Medico medico;

    @ManyToOne
    @JoinColumn(name = "id_paciente") // clave foránea en la tabla turno
    private Paciente paciente;

    public Turno(LocalDate fecha, int hora, int minuto) {
        this.fecha = fecha;
        this.hora = hora;
        this.minuto = minuto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }
}
