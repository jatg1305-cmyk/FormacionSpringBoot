package com.muerte.lenta.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "user_model")
@Getter //creacion de getters con la notacion importada de lombok
@Setter //creacion de setters con la notacion importada de lombok
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "documento")
    private String documentNumber;
    @Column(name = "tipoDocumento")
    private String documentType;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private String fechaNacimiento;
    private String direccion;
    private String sanguineo;
    private char rh;
    private String representanteLegal;
    private int telefono;

}
