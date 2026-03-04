package com.demo.controller;

import com.demo.model.EmpleadoDTO;
import com.demo.service.IEmpleadoService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/empleado")
public class EmpleadoController {

    private final IEmpleadoService service;

    public EmpleadoController(IEmpleadoService service) {
        this.service = service;
    }

    @Operation(summary = "Consulta un empleado por id.")
    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoDTO> getById(@PathVariable Long id)
    {
        EmpleadoDTO respuesta = service.getById(id);
        return new ResponseEntity<>(respuesta, HttpStatus.FOUND);
    }

    @Operation(summary = "Consulta todos los empleados.")
    @GetMapping("/all")
    public ResponseEntity<List<EmpleadoDTO>> getAll()
    {
        List<EmpleadoDTO> respuesta = service.getAll();
        return new ResponseEntity<>(respuesta, HttpStatus.FOUND);
    }

    @Operation(summary = "Guarda uno o mas empleados.")
    @PostMapping()
    public ResponseEntity<List<EmpleadoDTO>> save(@RequestBody List<EmpleadoDTO> request)
    {
        List<EmpleadoDTO> respuesta = service.save(request);
        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @Operation(summary = "Actualiza los datos de un empleado")
    @PutMapping
    public ResponseEntity<EmpleadoDTO> actualiza(@RequestBody EmpleadoDTO request)
    {
        EmpleadoDTO respuesta = service.actualiza(request);
        return new ResponseEntity<>(respuesta, HttpStatus.ACCEPTED);
    }

    @Operation(summary = "Elimna un empleado por id")
    @DeleteMapping("/{id}")
    public ResponseEntity<EmpleadoDTO> borrar(@PathVariable Long id)
    {
        EmpleadoDTO respuesta = service.borrar(id);
        return new ResponseEntity<>(respuesta, HttpStatus.ACCEPTED);
    }

}
