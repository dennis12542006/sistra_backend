package com.sistra.sistra_backend.controller;

import com.sistra.sistra_backend.model.Alumno;
import com.sistra.sistra_backend.service.AlumnoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("sistra/alumnos")
@RequiredArgsConstructor
public class AlumnoController {

    private final AlumnoService alumnoService;

    // crear al alumno
    @PostMapping
    public ResponseEntity<?> crearAlumno(@RequestBody Alumno alumno){
        try {
            Alumno nuevoAlumno = alumnoService.crearAlumno(alumno);
            return ResponseEntity.ok(nuevoAlumno);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // obtener todos los alumnos
    @GetMapping
    public ResponseEntity<List<Alumno>> obtenerTodosLosAlumnos() {
        List<Alumno> alumnos = alumnoService.obtenerTodosLosAlumnos();
        return ResponseEntity.ok(alumnos);
    }

    @GetMapping("/numeroDocumento/{numeroDocumento}")
    public ResponseEntity<?> obtenerAlumnoPorNumeroDocumento(@PathVariable String numeroDocumento){
        return alumnoService.obtenerAlumnoPorNumeroDocumento(numeroDocumento)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    //encontrar por codigo
    @GetMapping("/codigo/{codigoAlumno}")
    public ResponseEntity<?> obtenerAlumnoPorCodigo(@PathVariable String codigoAlumno) {
        return alumnoService.obtenerAlumnoPorCodigo(codigoAlumno)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //actualizar por codigo
    @PutMapping("/codigo/{codigoAlumno}")
    public ResponseEntity<?> actualizarAlumno(

            @PathVariable String codigoAlumno,
            @RequestBody Alumno alumnoActualizado) {
        try {
            Alumno alumnoActualizadoResult = alumnoService.actualizarAlumno(codigoAlumno, alumnoActualizado);
            return ResponseEntity.ok(alumnoActualizadoResult);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //borrar por codigo
    @DeleteMapping("/codigo/{codigoAlumno}")
    public ResponseEntity<?> eliminarAlumno(@PathVariable String codigoAlumno) {
        try {
            alumnoService.eliminarAlumno(codigoAlumno);
            return ResponseEntity.ok().body("Alumno con código " + codigoAlumno + " eliminado correctamente");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}


