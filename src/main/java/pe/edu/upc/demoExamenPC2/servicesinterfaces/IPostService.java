package pe.edu.upc.demoExamenPC2.servicesinterfaces;


import pe.edu.upc.demoExamenPC2.entiities.Post;

import java.time.LocalDate;
import java.util.List;

public interface IPostService {
    public List<Post> list();
    public void insert(Post post);
    public Post listId(int id);
    public void update(Post p);
    public void delete(int id);
    public List<Post> buscarPorFecha(LocalDate fecha);
}
