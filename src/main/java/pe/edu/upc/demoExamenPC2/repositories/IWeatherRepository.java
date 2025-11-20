package pe.edu.upc.demoExamenPC2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.upc.demoExamenPC2.entiities.Weather;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IWeatherRepository extends JpaRepository<Weather, Integer> {
    @Query("Select w from Weather w where w.dateWeather =:fecha")
    public List<Weather> buscarPorFecha(@Param("fecha") LocalDate fecha);
}
