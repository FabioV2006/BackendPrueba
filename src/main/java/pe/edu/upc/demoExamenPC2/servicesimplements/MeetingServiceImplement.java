package pe.edu.upc.demoExamenPC2.servicesimplements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.demoExamenPC2.entiities.Meeting;
import pe.edu.upc.demoExamenPC2.entiities.Post;
import pe.edu.upc.demoExamenPC2.repositories.IMeetingRepository;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IMeetingService;

import java.time.LocalDate;
import java.util.List;
@Service
public class MeetingServiceImplement implements IMeetingService {
    @Autowired
    private IMeetingRepository R;
    @Override
    public List<Meeting> list() {
        return R.findAll();
    }

    @Override
    public void insert(Meeting m) {
        R.save(m);
    }

    @Override
    public Meeting listId(int id) {
        return R.findById(id).orElse(new Meeting());

    }

    @Override
    public void update(Meeting m) {
        R.save(m);
    }

    @Override
    public void delete(int id) {
        R.deleteById(id);
    }

    @Override
    public List<Meeting> buscarPorFecha(LocalDate fecha) {
        return R.buscarPorFecha(fecha);
    }
}
