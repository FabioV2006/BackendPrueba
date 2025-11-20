package pe.edu.upc.demoExamenPC2.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.demoExamenPC2.dtos.SerieDTO;
import pe.edu.upc.demoExamenPC2.dtos.WeatherDTO;
import pe.edu.upc.demoExamenPC2.entiities.Serie;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.ISerieService;


import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/series")
public class SerieController {
    @Autowired
    private ISerieService sS;

    @GetMapping("/listas")
    public List<SerieDTO> listar() {
        return sS.list().stream().map(y -> {
            ModelMapper m = new ModelMapper();
            return m.map(y, SerieDTO.class);
        }).collect(Collectors.toList());
    }

    @PostMapping("/inserciones")
    public void insertar(@RequestBody SerieDTO dto) {
        ModelMapper m = new ModelMapper();
        Serie s = m.map(dto, Serie.class);
        sS.insert(s);

    }

    @GetMapping("/{id}")
    public SerieDTO buscarId(@PathVariable("id") int id) {
        ModelMapper m = new ModelMapper();
        SerieDTO dto = m.map(sS.listId(id), SerieDTO.class);
        return dto;
    }

    @PutMapping("/actualizaciones")
    public void modificar(@RequestBody SerieDTO dto) {
        ModelMapper m = new ModelMapper();
        Serie ps = m.map(dto, Serie.class);
        sS.update(ps);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        sS.delete(id);
    }

    @GetMapping("/fechas")
    public List<WeatherDTO> buscarFecha(@RequestParam String genero) {
        return sS.buscar(genero).stream().map(y -> {
            ModelMapper m = new ModelMapper();
            return m.map(y, WeatherDTO.class);
        }).collect(Collectors.toList());
    }
}

