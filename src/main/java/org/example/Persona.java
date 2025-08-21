package org.example;


import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED) //se acerca a la tercer forma normal
public abstract class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_persona;

    private String nombre;
    private String apellido;
    private long dni;

    @OneToOne //relacion 1 a 1 con domicilio
    @JoinColumn(name = "id_domicilio", referencedColumnName = "id_domicilio") // dueña de la FK
    private Domicilio domicilio;

    public Persona(String nombre, String apellido, long dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }

    public Persona() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public long getDni() {
        return dni;
    }

    public void setDni(long dni) {
        this.dni = dni;
    }

    public Domicilio getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(Domicilio domicilio) {
        this.domicilio = domicilio;
    }
}
