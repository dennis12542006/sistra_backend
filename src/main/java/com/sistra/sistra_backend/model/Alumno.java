package com.sistra.sistra_backend.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "alumno")
@Data
public class Alumno {

  // id pk
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_alumno")
  private Long idAlumno;

  // columnas tabla Almuno
  @Column(name = "codigo_alumno", nullable = false, unique = true, length = 30)
  private String codigoAlumno;

  @Column(name = "numero_documento", nullable = false, unique = true, length = 30)
  private String numeroDocumento;

  @Column(name = "tipo_documento", nullable = false, length = 30)
  private String tipoDocumento;

  @Column(name = "primer_nombre", nullable = false, length = 100)
  private String primerNombre;

  @Column(name = "segundo_nombre", length = 100)
  private String segundoNombre;

  @Column(name = "primer_apellido", nullable = false, length = 100)
  private String primerApellido;

  @Column(name = "segundo_apellido", nullable = false, length = 100)
  private String segundoApellido;

  @Column(name = "fecha_nacimiento")
  private LocalDate fechaNacimiento;

  @Column(name = "telefono", length = 30)
  private String telefono;

  @Column(name = "email", length = 255)
  private String email;

  @Column(name = "direccion", length = 255)
  private String direccion;

  // faltan las relaciones, acuerdate de crearlas

  // constructor vacio
  public Alumno() {}

  // constructor
  public Alumno(
          String codigoAlumno,
          String numeroDocumento,
          String tipoDocumento,
          String primerNombre,
          String segundoNombre,
          String primerApellido,
          String segundoApellido,
          LocalDate fechaNacimiento,
          String telefono,
          String email,
          String direccion) {
    this.codigoAlumno = codigoAlumno;
    this.numeroDocumento = numeroDocumento;
    this.tipoDocumento = tipoDocumento;
    this.primerNombre = primerNombre;
    this.segundoNombre = segundoNombre;
    this.primerApellido = primerApellido;
    this.segundoApellido = segundoApellido;
    this.fechaNacimiento = fechaNacimiento;
    this.telefono = telefono;
    this.email = email;
    this.direccion = direccion;
  }
}
