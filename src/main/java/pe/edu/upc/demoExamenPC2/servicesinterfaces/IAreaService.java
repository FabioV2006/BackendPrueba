package pe.edu.upc.demoExamenPC2.servicesinterfaces;

import pe.edu.upc.demoExamenPC2.entiities.Area;

import java.util.List;

public interface IAreaService {
    public List<Area> list();
    public void insert(Area a);
    public Area listId(int id);
    public void update(Area a);
    public void delete(int id);
    public List<Area> find(double p);
}
