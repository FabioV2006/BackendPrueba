package pe.edu.upc.demoExamenPC2.servicesimplements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.demoExamenPC2.entiities.Serie;
import pe.edu.upc.demoExamenPC2.repositories.ISerieRepository;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.ISerieService;


import java.util.List;
@Service
public class SerieServiceImplement implements ISerieService {
    @Autowired
    private ISerieRepository R;
    @Override
    public List<Serie> list() {
        return R.findAll();
    }

    @Override
    public void insert(Serie s) {
        R.save(s);
    }

    @Override
    public Serie listId(int id) {
        return R.findById(id).orElse(new Serie());

    }

    @Override
    public void update(Serie s) {
        R.save(s);
    }

    @Override
    public void delete(int id) {
        R.deleteById(id);
    }

    @Override
    public List<Serie> buscar(String genero) {
        return R.buscar(genero);
    }
}
