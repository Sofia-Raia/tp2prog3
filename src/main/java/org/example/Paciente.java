package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
public class Paciente extends Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_paciente;

    private int nro_socio;

    @OneToMany(mappedBy = "paciente") //relacion depaciente  1:n con turno
    private Set<Turno> turnos = new LinkedHashSet<>();

    @OneToOne(mappedBy = "paciente") //1:1 con HistoriClinica
    private HistoriaClinica historiaClinica;

    public Paciente(String nombre, String apellido, long dni, int nro_socio) {
        super(nombre, apellido, dni);
        this.nro_socio = nro_socio;
    }

    public Paciente() {
    }

    public int getNro_socio() {
        return nro_socio;
    }

    public void setNro_socio(int nro_socio) {
        this.nro_socio = nro_socio;
    }

    public Set<Turno> getTurnos() {
        return turnos;
    }

    public void setTurnos(Set<Turno> turnos) {
        this.turnos = turnos;
    }

    /////////////////////////////////////////////////////////
    public void agregarTurno(Turno turno) {
        turnos.add(turno);
        turno.setPaciente(this);
    }

    public void quitarTurno(Turno turno) {
        turnos.remove(turno);
        turno.setPaciente(null);
    }
}
