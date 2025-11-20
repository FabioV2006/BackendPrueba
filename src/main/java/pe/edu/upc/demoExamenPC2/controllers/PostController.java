package pe.edu.upc.demoExamenPC2.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.demoExamenPC2.dtos.PostDTO;
import pe.edu.upc.demoExamenPC2.entiities.Post;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IPostService;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/publicaciones")
public class PostController {
    @Autowired
    private IPostService postS;

    @GetMapping("/listas")
    public List<PostDTO> listar() {
        return postS.list().stream().map(y -> {
            ModelMapper m = new ModelMapper();
            return m.map(y, PostDTO.class);
        }).collect(Collectors.toList());
    }

    @PostMapping("/inserciones")
    public void insertar(@RequestBody PostDTO postDTO) {
        ModelMapper m = new ModelMapper();
        Post p = m.map(postDTO, Post.class);
        postS.insert(p);

    }

    @GetMapping("/{id}")
    public PostDTO buscarId(@PathVariable("id") int id) {
        ModelMapper m = new ModelMapper();
        PostDTO dto = m.map(postS.listId(id), PostDTO.class);
        return dto;
    }

    @PutMapping("/actualizaciones")
    public void modificar(@RequestBody PostDTO dto) {
        ModelMapper m = new ModelMapper();
        Post p = m.map(dto, Post.class);
        postS.update(p);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        postS.delete(id);
    }

    @GetMapping("/fechas")
    public List<PostDTO> buscarFecha(@RequestParam LocalDate fecha) {
        return postS.buscarPorFecha(fecha).stream().map(y -> {
            ModelMapper m = new ModelMapper();
            return m.map(y, PostDTO.class);
        }).collect(Collectors.toList());
    }
}
