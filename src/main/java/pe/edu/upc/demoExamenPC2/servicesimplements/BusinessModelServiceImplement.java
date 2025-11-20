package pe.edu.upc.demoExamenPC2.servicesimplements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.demoExamenPC2.entiities.BusinessModel;
import pe.edu.upc.demoExamenPC2.repositories.IBusinessModelRepository;
import pe.edu.upc.demoExamenPC2.servicesinterfaces.IBusinessModelService;

import java.util.List;
@Service
public class BusinessModelServiceImplement implements IBusinessModelService {
    @Autowired
    private IBusinessModelRepository R;

    @Override
    public List<BusinessModel> list() {
        return R.findAll();
    }

    @Override
    public void insert(BusinessModel b) {
        R.save(b);
    }

    @Override
    public BusinessModel listId(int id) {
        return R.findById(id).orElse(new BusinessModel());

    }

    @Override
    public void update(BusinessModel b) {
        R.save(b);
    }

    @Override
    public void delete(int id) {
        R.deleteById(id);
    }

    @Override
    public List<BusinessModel> buscarPorTipo(String tipo) {
        return R.buscarPorTipo(tipo);
    }
}
