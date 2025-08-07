package com.testbackend.pfinal.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.testbackend.pfinal.entities.AutomovilBD;
import com.testbackend.pfinal.repositories.AutomovilRepository;

@RestController
@RequestMapping("/automoviles")
public class AutomovilController {

    @Autowired
    private AutomovilRepository automovilRepository;

    // Endpoint para registrar un automóvil
    @PostMapping("/insert")
    public ResponseEntity<?> insertarAutomovil(@RequestBody AutomovilBD automovil) {
        Map<String, Object> response = new HashMap<>();

        // Validación de campos obligatorios
        if (automovil.getMarca() == null || automovil.getMarca().isEmpty() ||
            automovil.getModelo() == null || automovil.getModelo().isEmpty() ||
            automovil.getTransmision() == null || automovil.getTransmision().isEmpty() ||
            automovil.getCombustible() == null || automovil.getCombustible().isEmpty() ||
            automovil.getColor() == null || automovil.getColor().isEmpty() ||
            automovil.getAño() <= 0) {

            response.put("mensaje", "Todos los campos del automóvil deben estar completos y válidos.");
            return ResponseEntity.badRequest().body(response);
        }

        // Guardar el automóvil en la base de datos
        AutomovilBD nuevoAutomovil = automovilRepository.save(automovil);
        return ResponseEntity.ok(nuevoAutomovil);

                
    }

    //endoint para obtener todos los automóviles
        @PostMapping("/getAll")
        public ResponseEntity<Map<String, Object>> obtenerAutomoviles() {
            Map<String, Object> response = new HashMap<>();
            response.put("datos", automovilRepository.findAll());
            return ResponseEntity.ok(response);
        }


        // Endpoint para eliminar un automóvil por ID
        @PostMapping("/delete")
        public ResponseEntity<Map<String, Object>> eliminarAutomovil(@RequestBody Map<String, Long> request) {
            Map<String, Object> response = new HashMap<>();
            Long id = request.get("id");

            if (id == null) {
                response.put("mensaje", "El ID del automóvil es requerido");
                return ResponseEntity.badRequest().body(response);
            }

            if (!automovilRepository.existsById(id)) {
                response.put("mensaje", "Automóvil no encontrado");
                return ResponseEntity.status(404).body(response);
            }

            automovilRepository.deleteById(id);
            response.put("mensaje", "Automóvil eliminado correctamente");
            return ResponseEntity.ok(response);
        }

        // Endpoint para actualizar un automóvil
        @PostMapping("/update")
        public ResponseEntity<?> actualizarAutomovil(@RequestBody AutomovilBD automovil) {
            Map<String, Object> response = new HashMap<>();

            if (automovil.getId() == null || !automovilRepository.existsById(automovil.getId())) {
                response.put("mensaje", "El ID del automóvil es requerido o no existe");
                return ResponseEntity.badRequest().body(response);
            }

            // Validación de campos obligatorios
            if (automovil.getMarca() == null || automovil.getMarca().isEmpty() ||
                automovil.getModelo() == null || automovil.getModelo().isEmpty() ||
                automovil.getTransmision() == null || automovil.getTransmision().isEmpty() ||
                automovil.getCombustible() == null || automovil.getCombustible().isEmpty() ||
                automovil.getColor() == null || automovil.getColor().isEmpty() ||
                automovil.getAño() <= 0) {

                response.put("mensaje", "Todos los campos del automóvil deben estar completos y válidos.");
                return ResponseEntity.badRequest().body(response);
            }

            // Actualizar el automóvil en la base de datos
            AutomovilBD actualizado = automovilRepository.save(automovil);
            return ResponseEntity.ok(actualizado);
        }

}
