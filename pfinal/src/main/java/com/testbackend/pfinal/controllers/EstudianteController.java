package com.testbackend.pfinal.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.testbackend.pfinal.entities.Students;
import com.testbackend.pfinal.repositories.StudentsRepository;
@RestController
@RequestMapping("/students")
public class EstudianteController {

    @Autowired //this for dependency injection
    private StudentsRepository studentsRepository;


    // Endpoint para registrar un estudiante
    @PostMapping("/insert")
    public ResponseEntity<Map<String, Object>> insertarEstudiante(@RequestBody Students student) {
        Map<String, Object> response = new HashMap<>();

        // Validación de campos obligatorios
        if (student.getName() == null || student.getEmail() == null ||
            student.getName().isEmpty() || student.getEmail().isEmpty()) 
        {
            response.put("mensaje", "El nombre y el correo no pueden estar vacíos");
            return ResponseEntity.badRequest().body(response);
        }

        // Validación de formato de correo electrónico
        if (!student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            response.put("mensaje", "El correo electrónico no tiene un formato válido");
            return ResponseEntity.badRequest().body(response);
        }

        // Guardar el estudiante en la base de datos
        Students guardado = studentsRepository.save(student);
        response.put("mensaje", "Estudiante registrado correctamente");
        response.put("datos", guardado);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
}

    // Endpoint para obtener todos los estudiantes      
    @PostMapping("/getAll")
    public ResponseEntity<Map<String, Object>> obtenerEstudiantes() {
        Map<String, Object> response = new HashMap<>();
        response.put("datos", studentsRepository.findAll());
        return ResponseEntity.ok(response);
    }

    // Endpoint para eliminar un estudiante por ID
    @PostMapping("/delete")
    public ResponseEntity<Map<String, Object>> eliminarEstudiante(@RequestBody Map<String, Long> request) {

        Map<String, Object> response = new HashMap<>();
        Long id = request.get("id");

        if (id == null) {
            response.put("mensaje", "El ID del estudiante es requerido");
            return ResponseEntity.badRequest().body(response);
        }

        studentsRepository.deleteById(id);
        response.put("mensaje", "Estudiante eliminado correctamente");
        return ResponseEntity.ok(response);
    }


    // Endpoint para actualizar un estudiante
    @PostMapping("/update")
    public ResponseEntity<Map<String, Object>> actualizarEstudiante(@RequestBody Students student) {
        Map<String, Object> response = new HashMap<>();

        // Validación de campos obligatorios
        if (student.getId() == null) {
            response.put("mensaje", "El ID del estudiante es requerido");
            return ResponseEntity.badRequest().body(response);
        }

        if (student.getName() == null || student.getEmail() == null ||
            student.getName().isEmpty() || student.getEmail().isEmpty()) {
            response.put("mensaje", "El nombre y el correo no pueden estar vacíos");
            return ResponseEntity.badRequest().body(response);
        }

        // Validación de formato de correo electrónico
        if (!student.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            response.put("mensaje", "El correo electrónico no tiene un formato válido");
            return ResponseEntity.badRequest().body(response);
        }

        // Actualizar el estudiante en la base de datos
        Students actualizado = studentsRepository.save(student);
        response.put("mensaje", "Estudiante actualizado correctamente");
        response.put("datos", actualizado);
        return ResponseEntity.ok(response);
    }
      }
