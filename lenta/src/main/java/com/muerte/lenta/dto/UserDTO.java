package com.muerte.lenta.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UserDTO {

    //crear atributos qeu coicidedan con la bd

    private int documento;
    private String tipoDocumento;
    private String primerNombre;
    private String segundoNombre;
    private  String primerApellido;
    private  String segundoApellido;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate fechaNacimiento;
    private int edad;
    private String ciudadDeNacimiento;
    private String direccion;
    private String sanguineo;
    private int rh;
    private String representanteLegal;
    private int telefono;
}
