package pe.edu.upc.demoExamenPC2.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.demoExamenPC2.dtos.MeetingDTO;
import pe.edu.upc.demoExamenPC2.dtos.PostDTO;
import pe.edu.upc.demoExamenPC2.entiities.Meeting;
import pe.edu.upc.demoExamenPC2.entiities.Post;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IMeetingService;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IPostService;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/reuniones")
public class MeetingController {
    @Autowired
    private IMeetingService mS;

    @GetMapping("/listas")
    public List<MeetingDTO> listar() {
        return mS.list().stream().map(y -> {
            ModelMapper m = new ModelMapper();
            return m.map(y, MeetingDTO.class);
        }).collect(Collectors.toList());
    }

    @PostMapping("/inserciones")
    public void insertar(@RequestBody MeetingDTO dto) {
        ModelMapper m = new ModelMapper();
        Meeting me = m.map(dto, Meeting.class);
        mS.insert(me);

    }

    @GetMapping("/{id}")
    public MeetingDTO buscarId(@PathVariable("id") int id) {
        ModelMapper m = new ModelMapper();
        MeetingDTO dto = m.map(mS.listId(id), MeetingDTO.class);
        return dto;
    }

    @PutMapping("/actualizaciones")
    public void modificar(@RequestBody MeetingDTO dto) {
        ModelMapper m = new ModelMapper();
        Meeting me = m.map(dto, Meeting.class);
        mS.update(me);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        mS.delete(id);
    }

    @GetMapping("/fechas")
    public List<MeetingDTO> buscarFecha(@RequestParam LocalDate fecha) {
        return mS.buscarPorFecha(fecha).stream().map(y -> {
            ModelMapper m = new ModelMapper();
            return m.map(y, MeetingDTO.class);
        }).collect(Collectors.toList());
    }
}


