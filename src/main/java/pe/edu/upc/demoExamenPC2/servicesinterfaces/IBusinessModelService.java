package pe.edu.upc.demoExamenPC2.servicesinterfaces;

import pe.edu.upc.demoExamenPC2.entiities.BusinessModel;

import java.util.List;

public interface IBusinessModelService {
    public List<BusinessModel> list();
    public void insert(BusinessModel b);
    public BusinessModel listId(int id);
    public void update(BusinessModel b);
    public void delete(int id);
    public List<BusinessModel> buscarPorTipo(String tipo);
}
