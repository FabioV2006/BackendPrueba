package pe.edu.upc.demoExamenPC2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.edu.upc.demoExamenPC2.entiities.Post;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IPostRepository extends JpaRepository<Post, Integer> {
    @Query("Select p from Post p where p.datePost =:fecha")
    public List<Post> buscarPorFecha(@Param("fecha") LocalDate fecha);
}
