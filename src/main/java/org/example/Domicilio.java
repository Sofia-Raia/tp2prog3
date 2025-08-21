package org.example;

import jakarta.persistence.*;

@Entity
public class Domicilio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_domicilio;

    private String localidad;
    private String calle;
    private int nuemero;

    @OneToOne(mappedBy = "domicilio") // Relación inversa con persona
    private Persona persona;

    public Domicilio(String localidad, String calle, int nuemero) {
        this.localidad = localidad;
        this.calle = calle;
        this.nuemero = nuemero;
    }

    public Domicilio() {
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNuemero() {
        return nuemero;
    }

    public void setNuemero(int nuemero) {
        this.nuemero = nuemero;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }
}
