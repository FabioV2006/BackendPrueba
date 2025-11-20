package pe.edu.upc.demoExamenPC2.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.demoExamenPC2.dtos.AreaDTO;
import pe.edu.upc.demoExamenPC2.entiities.Area;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IAreaService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/areas")
public class AreaController {

    @Autowired
    private IAreaService aS;


    @GetMapping
    public List<AreaDTO> listar() {

        return aS.list().stream().map(x -> {
            ModelMapper m = new ModelMapper();
            return m.map(x, AreaDTO.class);
        }).collect(Collectors.toList());
    }
    @GetMapping("/busquedas")
    public List<AreaDTO> buscar(@RequestParam double p) {
        return aS.find(p).stream().map(x -> {
            ModelMapper m = new ModelMapper();
            return m.map(x, AreaDTO.class);
        }).collect(Collectors.toList());
    }


    @PostMapping
    public void insertar(@RequestBody AreaDTO dto) {
        ModelMapper m = new ModelMapper();
        Area a = m.map(dto, Area.class);
        aS.insert(a);
    }

    @GetMapping("/{id}")
    public AreaDTO buscarId(@PathVariable("id") int id) {
        ModelMapper m = new ModelMapper();
        AreaDTO dto = m.map(aS.listId(id), AreaDTO.class);
        return dto;
    }

    @PutMapping
    public void modificar(@RequestBody AreaDTO dto) {
        ModelMapper m = new ModelMapper();
        Area a = m.map(dto, Area.class);
        aS.update(a);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        aS.delete(id);
    }
}
