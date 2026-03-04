package com.demo.service;

import com.demo.model.EmpleadoDTO;

import java.util.List;

public interface IEmpleadoService {

    EmpleadoDTO getById(Long id);
    List<EmpleadoDTO> getAll();
    List<EmpleadoDTO> save(List<EmpleadoDTO> request);
    EmpleadoDTO actualiza(EmpleadoDTO request);
    EmpleadoDTO borrar(Long id);

}
