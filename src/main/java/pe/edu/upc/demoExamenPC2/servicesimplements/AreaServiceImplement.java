package pe.edu.upc.demoExamenPC2.servicesimplements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.demoExamenPC2.entiities.Area;
import pe.edu.upc.demoExamenPC2.repositories.IAreaRepository;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IAreaService;

import java.util.List;
@Service
public class AreaServiceImplement implements IAreaService {
    @Autowired
    private IAreaRepository aR;

    @Override
    public List<Area> list() {
        return aR.findAll();
    }

    @Override
    public void insert(Area a) {
        aR.save(a);
    }

    @Override
    public Area listId(int id) {
        return aR.findById(id).orElse(new Area());
    }

    @Override
    public void update(Area a) {
        aR.save(a);
    }

    @Override
    public void delete(int id) {
        aR.deleteById(id);
    }

    @Override
    public List<Area> find(double p) {
        return aR.buscarPorPresupuesto(p);
    }
}
