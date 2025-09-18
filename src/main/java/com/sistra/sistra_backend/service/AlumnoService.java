package com.sistra.sistra_backend.service;

import com.sistra.sistra_backend.model.Alumno;
import com.sistra.sistra_backend.repository.AlumnoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AlumnoService {

    private final AlumnoRepository alumnoRepository;

    // CREATE
    public Alumno crearAlumno(Alumno alumno) {
        // Validar que el código no exista
        if (alumnoRepository.existsByCodigoAlumno(alumno.getCodigoAlumno())) {
            throw new RuntimeException("El código de alumno ya existe: " + alumno.getCodigoAlumno());
        }

        // Validar que el documento no exista
        if (alumnoRepository.existsByNumeroDocumento(alumno.getNumeroDocumento())) {
            throw new RuntimeException("El número de documento ya existe: " + alumno.getNumeroDocumento());
        }

        return alumnoRepository.save(alumno);
    }

    // READ - todos los alumnos
    public List<Alumno> obtenerTodosLosAlumnos() {
        return alumnoRepository.findAll();
    }

    // READ - alumno por id
    public Optional<Alumno> obtenerAlumnoPorId(Long id) {
        return alumnoRepository.findById(id);
    }
    //READ - numero de documento
    public Optional<Alumno> obtenerAlumnoPorNumeroDocumento(String numeroDocumento){
        return alumnoRepository.findByNumeroDocumento(numeroDocumento);
    }

    // READ - alumno por codigo
    public Optional<Alumno> obtenerAlumnoPorCodigo(String codigoAlumno) {
        return alumnoRepository.findByCodigoAlumno(codigoAlumno);
    }

    // UPDATE
    public Alumno actualizarAlumno(String codigoAlumno, Alumno alumnoActualizado) {
        Alumno a = alumnoRepository.findByCodigoAlumno(codigoAlumno)

                .orElseThrow(() -> new RuntimeException("Alumno no encontrado con el CODIGO: " + codigoAlumno));
        a.setEmail("email@email.com");
         alumnoRepository.save(a);
        return a;
    }

    // DELETE
    @Transactional
    public void eliminarAlumno(String codigoAlumno) {
        if (!alumnoRepository.existsByCodigoAlumno(codigoAlumno)) {
            throw new RuntimeException("Alumno no encontrado con el CODIGO: " + codigoAlumno);
        }
        alumnoRepository.deleteByCodigoAlumno(codigoAlumno);
    }
}