package pe.edu.upc.demoExamenPC2.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.demoExamenPC2.dtos.AppDTO;
import pe.edu.upc.demoExamenPC2.dtos.CantidadDTO;
import pe.edu.upc.demoExamenPC2.dtos.SumaDTO;
import pe.edu.upc.demoExamenPC2.entiities.App;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IAppService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/aplicaciones")
public class AppController {

    @Autowired
    private IAppService appS;

    @GetMapping("/lista")
    public List<AppDTO> listar() {
        return appS.list().stream().map(y -> {
            ModelMapper m = new ModelMapper();
            return m.map(y, AppDTO.class);
        }).collect(Collectors.toList());
    }

    @PostMapping("/inserta")
    public void insertar(@RequestBody AppDTO appDTO) {
        ModelMapper m = new ModelMapper();
        App app = m.map(appDTO, App.class);
        appS.insert(app);

    }

    @GetMapping("/{id}")
    public AppDTO buscarId(@PathVariable("id") int id) {
        ModelMapper m = new ModelMapper();
        AppDTO dto = m.map(appS.listId(id), AppDTO.class);
        return dto;
    }

    @PutMapping
    public void modificar(@RequestBody AppDTO dto) {
        ModelMapper m = new ModelMapper();
        App a = m.map(dto, App.class);
        appS.update(a);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        appS.delete(id);
    }


    @GetMapping("/fechas")
    public List<AppDTO> buscarFechaImplementacion(@RequestParam LocalDate fecha) {
        return appS.buscarFecha(fecha).stream().map(y -> {
            ModelMapper m = new ModelMapper();
            return m.map(y, AppDTO.class);
        }).collect(Collectors.toList());
    }
    @GetMapping("/cantidades")
    public List<CantidadDTO> cantidad(){
        List<CantidadDTO> dtoLista=new ArrayList<>();
        List<String[]> fila=appS.cantidadAppsPorArea();
        for(String[]columna:fila){
            CantidadDTO dto=new CantidadDTO();
            dto.setNameArea(columna[0]);
            dto.setQuantityApp(Integer.parseInt(columna[1]));
            dtoLista.add(dto);
        }
        return dtoLista;
    }
    @GetMapping("/sumas")
    public List<SumaDTO> suma(){
        List<SumaDTO> dtoLista=new ArrayList<>();
        List<String[]> fila=appS.amountAppByArea();
        for(String[]columna:fila){
            SumaDTO dto=new SumaDTO();
            dto.setNameArea(columna[0]);
            dto.setAmountApp(Double.parseDouble(columna[1]));
            dtoLista.add(dto);
        }
        return dtoLista;
    }
}
