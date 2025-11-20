package pe.edu.upc.demoExamenPC2.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.demoExamenPC2.dtos.WeatherDTO;
import pe.edu.upc.demoExamenPC2.entiities.Weather;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IWeatherService;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/climas")
public class WeatherController {
    @Autowired
    private IWeatherService wS;

    @GetMapping("/listas")
    public List<WeatherDTO> listar() {
        return wS.list().stream().map(y -> {
            ModelMapper m = new ModelMapper();
            return m.map(y, WeatherDTO.class);
        }).collect(Collectors.toList());
    }

    @PostMapping("/inserciones")
    public void insertar(@RequestBody WeatherDTO weatherDTO) {
        ModelMapper m = new ModelMapper();
        Weather w = m.map(weatherDTO, Weather.class);
        wS.insert(w);

    }

    @GetMapping("/{id}")
    public WeatherDTO buscarId(@PathVariable("id") int id) {
        ModelMapper m = new ModelMapper();
        WeatherDTO dto = m.map(wS.listId(id), WeatherDTO.class);
        return dto;
    }

    @PutMapping("/actualizaciones")
    public void modificar(@RequestBody WeatherDTO dto) {
        ModelMapper m = new ModelMapper();
        Weather p = m.map(dto, Weather.class);
        wS.update(p);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        wS.delete(id);
    }

    @GetMapping("/fechas")
    public List<WeatherDTO> buscarFecha(@RequestParam LocalDate fecha) {
        return wS.buscarPorFecha(fecha).stream().map(y -> {
            ModelMapper m = new ModelMapper();
            return m.map(y, WeatherDTO.class);
        }).collect(Collectors.toList());
    }
}

