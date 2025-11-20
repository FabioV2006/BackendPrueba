package pe.edu.upc.demoExamenPC2.servicesinterfaces;

import pe.edu.upc.demoExamenPC2.entiities.App;

import java.time.LocalDate;
import java.util.List;

public interface IAppService {
    public List<App> list();
    public void insert(App app);
    public App listId(int id);
    public void update(App a);
    public void delete(int id);


    public List<App> buscarFecha(LocalDate fecha);


    public List<String[]> cantidadAppsPorArea();
    public List<String[]> amountAppByArea();

}
