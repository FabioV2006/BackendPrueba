package pe.edu.upc.demoExamenPC2.servicesinterfaces;

import pe.edu.upc.demoExamenPC2.entiities.Weather;

import java.time.LocalDate;
import java.util.List;

public interface IWeatherService {
    public List<Weather> list();
    public void insert(Weather w);
    public Weather listId(int id);
    public void update(Weather w);
    public void delete(int id);
    public List<Weather> buscarPorFecha(LocalDate fecha);
}
