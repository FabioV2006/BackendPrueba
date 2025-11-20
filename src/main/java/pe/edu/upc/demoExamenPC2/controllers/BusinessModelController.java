package pe.edu.upc.demoExamenPC2.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.demoExamenPC2.dtos.BusinessModelDTO;
import pe.edu.upc.demoExamenPC2.entiities.BusinessModel;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IBusinessModelService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/negocios")
public class BusinessModelController {
    @Autowired
    private IBusinessModelService mS;

    @GetMapping("/listados")
    public List<BusinessModelDTO> listar() {
        return mS.list().stream().map(y -> {
            ModelMapper m = new ModelMapper();
            return m.map(y, BusinessModelDTO.class);
        }).collect(Collectors.toList());
    }

    @PostMapping("/nuevos")
    public void insertar(@RequestBody BusinessModelDTO dto) {
        ModelMapper m = new ModelMapper();
        BusinessModel p = m.map(dto, BusinessModel.class);
        mS.insert(p);

    }

    @GetMapping("/{id}")
    public BusinessModelDTO buscarId(@PathVariable("id") int id) {
        ModelMapper m = new ModelMapper();
        BusinessModelDTO dto = m.map(mS.listId(id), BusinessModelDTO.class);
        return dto;
    }

    @PutMapping("/modificaciones")
    public void modificar(@RequestBody BusinessModelDTO dto) {
        ModelMapper m = new ModelMapper();
        BusinessModel b = m.map(dto, BusinessModel.class);
        mS.update(b);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        mS.delete(id);
    }

    @GetMapping("/tipos")
    public List<BusinessModelDTO> buscarTipo(@RequestParam String t) {
        return mS.buscarPorTipo(t).stream().map(y -> {
            ModelMapper m = new ModelMapper();
            return m.map(y, BusinessModelDTO.class);
        }).collect(Collectors.toList());
    }
}

