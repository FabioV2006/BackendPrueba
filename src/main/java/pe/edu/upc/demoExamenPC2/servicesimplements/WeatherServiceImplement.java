package pe.edu.upc.demoExamenPC2.servicesimplements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.demoExamenPC2.entiities.Post;
import pe.edu.upc.demoExamenPC2.entiities.Weather;
import pe.edu.upc.demoExamenPC2.repositories.IWeatherRepository;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IWeatherService;

import java.time.LocalDate;
import java.util.List;

@Service
public class WeatherServiceImplement implements IWeatherService {
    @Autowired
    private IWeatherRepository wR;

    @Override
    public List<Weather> list() {
        return wR.findAll();
    }

    @Override
    public void insert(Weather w) {
        wR.save(w);
    }

    @Override
    public Weather listId(int id) {
        return wR.findById(id).orElse(new Weather());
    }

    @Override
    public void update(Weather w) {
        wR.save(w);
    }

    @Override
    public void delete(int id) {
        wR.deleteById(id);
    }

    @Override
    public List<Weather> buscarPorFecha(LocalDate fecha) {
        return wR.buscarPorFecha(fecha);
    }
}
