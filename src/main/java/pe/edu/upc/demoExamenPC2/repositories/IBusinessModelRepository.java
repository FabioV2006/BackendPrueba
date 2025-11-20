package pe.edu.upc.demoExamenPC2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.upc.demoExamenPC2.entiities.BusinessModel;

import java.util.List;

@Repository
public interface IBusinessModelRepository extends JpaRepository<BusinessModel, Integer> {
    @Query("Select b from BusinessModel b where b.typeBusinessModel =:tipo")
    public List<BusinessModel> buscarPorTipo(@Param("tipo") String tipo);
}
