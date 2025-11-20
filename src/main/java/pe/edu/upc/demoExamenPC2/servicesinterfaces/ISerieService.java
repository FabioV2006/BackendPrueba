package pe.edu.upc.demoExamenPC2.servicesinterfaces;

import pe.edu.upc.demoExamenPC2.entiities.Serie;

import java.util.List;

public interface ISerieService {
    public List<Serie> list();
    public void insert(Serie s);
    public Serie listId(int id);
    public void update(Serie s);
    public void delete(int id);
    public List<Serie> buscar(String genero);
}
