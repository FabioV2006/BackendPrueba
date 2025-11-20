package pe.edu.upc.demoExamenPC2.servicesinterfaces;

import pe.edu.upc.demoExamenPC2.entiities.Meeting;
import pe.edu.upc.demoExamenPC2.entiities.Post;

import java.time.LocalDate;
import java.util.List;

public interface IMeetingService {
    public List<Meeting> list();
    public void insert(Meeting m);
    public Meeting listId(int id);
    public void update(Meeting m);
    public void delete(int id);
    public List<Meeting> buscarPorFecha(LocalDate fecha);
}
