package com.demo.service.impl;

import com.demo.entity.EmpleadoEntity;
import com.demo.model.EmpleadoDTO;
import com.demo.repository.EmpleadoRepository;
import com.demo.service.IEmpleadoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class EmpleadoService implements IEmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    @Override
    public EmpleadoDTO getById(Long id) {
        EmpleadoEntity entity = empleadoRepository.findById(id)
                .orElseThrow( () -> new RuntimeException("Empleado no encontrado"));

        EmpleadoDTO data = EmpleadoDTO.builder()
                .id(entity.getId())
                .primerNombre(entity.getPrimerNombre())
                .segundoNombre(entity.getSegundoNombre())
                .apellidoPaterno(entity.getApellidoPaterno())
                .apellidoMaterno(entity.getApellidoMaterno())
                .edad(entity.getEdad())
                .sexo(entity.getSexo())
                .fechaNacimiento(entity.getFechaNacimiento().toString())
                .puesto(entity.getPuesto())
                .build();

        log.info("Conulta exitosa");
        return data;
    }

    @Override
    public List<EmpleadoDTO> getAll() {
        List<EmpleadoEntity> listaEntidades =  empleadoRepository.findAll();

        List<EmpleadoDTO> listaRespuesta = new ArrayList<>();
        if(!listaEntidades.isEmpty()){
            for (EmpleadoEntity item : listaEntidades){
                EmpleadoDTO data = EmpleadoDTO.builder()
                        .id(item.getId())
                        .primerNombre(item.getPrimerNombre())
                        .segundoNombre(item.getSegundoNombre())
                        .apellidoPaterno(item.getApellidoPaterno())
                        .apellidoMaterno(item.getApellidoMaterno())
                        .edad(item.getEdad())
                        .sexo(item.getSexo())
                        .fechaNacimiento(item.getFechaNacimiento().toString())
                        .puesto(item.getPuesto())
                        .build();
                listaRespuesta.add(data);
            }
        }
        log.info("Conulta exitosa");
        return listaRespuesta;
    }

    @Override
    public List<EmpleadoDTO> save(List<EmpleadoDTO> listaRequest) {
        //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy", Locale.ENGLISH);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        for (EmpleadoDTO request : listaRequest){
            LocalDate date = LocalDate.parse(request.getFechaNacimiento(), formatter);

            EmpleadoEntity entity = EmpleadoEntity.builder()
                    .primerNombre(request.getPrimerNombre())
                    .segundoNombre(request.getSegundoNombre())
                    .apellidoPaterno(request.getApellidoPaterno())
                    .apellidoMaterno(request.getApellidoMaterno())
                    .edad(request.getEdad())
                    .fechaNacimiento(date)
                    .sexo(request.getSexo())
                    .puesto(request.getPuesto())
                    .build();

            empleadoRepository.save(entity);
            log.info("Empleado guardado correctamente");
        }
        return listaRequest;
    }

    @Override
    public EmpleadoDTO actualiza(EmpleadoDTO request) {

        //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy", Locale.ENGLISH);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        // Parse the string into a LocalDate object
        LocalDate date = LocalDate.parse(request.getFechaNacimiento(), formatter);

        EmpleadoEntity entity = empleadoRepository.findById(request.getId())
                .orElseThrow( () -> new RuntimeException("Empleado no encontrado"));

        entity.setPrimerNombre(request.getPrimerNombre());
        entity.setSegundoNombre(request.getSegundoNombre());
        entity.setApellidoPaterno(request.getApellidoPaterno());
        entity.setApellidoMaterno(request.getApellidoMaterno());
        entity.setEdad(request.getEdad());
        entity.setSexo(request.getSexo());
        entity.setFechaNacimiento(date);
        entity.setPuesto(request.getPuesto());

        empleadoRepository.save(entity);
        log.info("Se actializo correctamente el empleado");
        return request;
    }

    @Override
    public EmpleadoDTO borrar(Long id) {
        EmpleadoEntity entity = empleadoRepository.findById(id)
                .orElseThrow( () -> new RuntimeException("Empleado no encontrado"));

        empleadoRepository.deleteById(id);
        EmpleadoDTO data = EmpleadoDTO.builder()
                .primerNombre(entity.getPrimerNombre())
                .segundoNombre(entity.getSegundoNombre())
                .apellidoPaterno(entity.getApellidoPaterno())
                .apellidoMaterno(entity.getApellidoMaterno())
                .edad(entity.getEdad())
                .fechaNacimiento(entity.getFechaNacimiento().toString())
                .sexo(entity.getSexo())
                .puesto(entity.getPuesto())
                .build();
        log.info("Empleado eliminado correctamente");
        return data;
    }
}
