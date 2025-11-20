package pe.edu.upc.demoExamenPC2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.upc.demoExamenPC2.entiities.Serie;

import java.util.List;
@Repository
public interface ISerieRepository extends JpaRepository<Serie, Integer> {
    @Query("Select s from Serie s where s.genderSerie =:gender")
    public List<Serie> buscar(@Param("gender") String gender);
}
