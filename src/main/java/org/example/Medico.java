package org.example;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class Medico extends Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_medico;

    private int matricula;
    private long celular;

    @ManyToMany //n:n de medicos con especialidades
    @JoinTable(
            name = "medico_especialidad", // nombre de la tabla intermedia
            joinColumns = @JoinColumn(name = "id_medico"), // FK hacia medico
            inverseJoinColumns = @JoinColumn(name = "id_especialidad") // FK hacia especialidad
    )
    private Set<Especialidad> especialidades = new LinkedHashSet<>();

    @OneToMany (mappedBy = "medico")//un medico tiene una lista de turnos
    private Set<Turno> turnos = new LinkedHashSet<>();


    public Medico(String nombre, String apellido, long dni, int matricula, long celular) {
        super(nombre, apellido, dni);
        this.matricula = matricula;
        this.celular = celular;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public long getCelular() {
        return celular;
    }

    public void setCelular(long celular) {
        this.celular = celular;
    }

    public Set<Especialidad> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(Set<Especialidad> especialidades) {
        this.especialidades = especialidades;
    }

    public Set<Turno> getTurnos() {
        return turnos;
    }

    public void setTurnos(Set<Turno> turnos) {
        this.turnos = turnos;
    }
/////////////////////////////////////////////////////////////////////
    public void agregarEspecialidad(Especialidad esp) {
        especialidades.add(esp);
        esp.getMedicos().add(this);
    }

    public void quitarEspecialidad(Especialidad esp) {
        especialidades.remove(esp);
        esp.getMedicos().remove(this);
    }

/// /////////////////////////////////////////////////////////////////
    public void agregarTurno(Turno turno) {
        turnos.add(turno);
        turno.setMedico(this);
    }
    public void quitarTurno(Turno turno) {
        turnos.remove(turno);
        turno.setMedico(null);
    }

}



