package pe.edu.upc.demoExamenPC2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.upc.demoExamenPC2.entiities.Meeting;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface IMeetingRepository extends JpaRepository<Meeting, Integer> {
    @Query("Select m from Meeting m  where m.dateMeeting =:fecha")
    public List<Meeting> buscarPorFecha(@Param("fecha") LocalDate fecha);
}