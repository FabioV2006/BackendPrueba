package pe.edu.upc.demoExamenPC2.servicesimplements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.edu.upc.demoExamenPC2.entiities.Post;
import pe.edu.upc.demoExamenPC2.repositories.IPostRepository;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IPostService;

import java.time.LocalDate;
import java.util.List;

@Service
public class PostServiceImplement implements IPostService {
    @Autowired
    private IPostRepository R;
    @Override
    public List<Post> list() {
        return R.findAll();
    }

    @Override
    public void insert(Post post) {
        R.save(post);
    }

    @Override
    public Post listId(int id) {
        return R.findById(id).orElse(new Post());

    }

    @Override
    public void update(Post p) {
        R.save(p);
    }

    @Override
    public void delete(int id) {
        R.deleteById(id);
    }

    @Override
    public List<Post> buscarPorFecha(LocalDate fecha) {
        return R.buscarPorFecha(fecha);
    }
}
