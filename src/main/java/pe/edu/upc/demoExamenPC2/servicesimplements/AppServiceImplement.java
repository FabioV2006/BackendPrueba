package pe.edu.upc.demoExamenPC2.servicesimplements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.demoExamenPC2.entiities.App;
import pe.edu.upc.demoExamenPC2.repositories.IAppRepository;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IAppService;

import java.time.LocalDate;
import java.util.List;

@Service
public class AppServiceImplement implements IAppService {

    @Autowired
    private IAppRepository appR;

    @Override
    public List<App> list() {
        return appR.findAll();
    }

    @Override
    public void insert(App app) {
        appR.save(app);
    }

    @Override
    public App listId(int id) {
        return appR.findById(id).orElse(new App());
    }

    @Override
    public void update(App a) {
        appR.save(a);
    }

    @Override
    public void delete(int id) {
        appR.deleteById(id);
    }

    @Override
    public List<App> buscarFecha(LocalDate fecha) {
        return appR.findByImplementationDateApp(fecha);
    }

    @Override
    public List<String[]> cantidadAppsPorArea() {
        return appR.quantityAppByArea();
    }

    @Override
    public List<String[]> amountAppByArea() {
        return appR.amountAppByArea();
    }
}
