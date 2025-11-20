package pe.edu.upc.demoExamenPC2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.upc.demoExamenPC2.entiities.Area;

import java.util.List;

@Repository
public interface IAreaRepository extends JpaRepository<Area,Integer> {

    @Query("Select a from Area a where a.budgetArea =:n")
    public List<Area> buscarPorPresupuesto(@Param("n") double n);
}
