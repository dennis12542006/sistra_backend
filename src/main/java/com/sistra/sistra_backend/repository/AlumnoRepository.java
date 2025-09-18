package com.sistra.sistra_backend.repository;

import com.sistra.sistra_backend.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository // esto marca la interfaz como el acceso a los datos
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {

    //metodos personalizados para busquedas

    //metodos de busqueda
    Optional<Alumno> findByNumeroDocumento(String numeroDocumento);
    Optional<Alumno> findByCodigoAlumno(String codigoAlumno);

    @Override
    Optional<Alumno> findById(Long aLong);

    //metodos de existencia
    boolean existsByCodigoAlumno(String codigoAlumno);
    boolean existsByNumeroDocumento(String numeroDocumento);

    //metodo de eliminacion
    void deleteByCodigoAlumno(String codigoAlumno);
}

