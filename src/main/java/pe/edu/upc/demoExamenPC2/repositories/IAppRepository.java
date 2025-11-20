package pe.edu.upc.demoExamenPC2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pe.edu.upc.demoExamenPC2.entiities.App;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IAppRepository extends JpaRepository<App, Integer> {
    public List<App> findByImplementationDateApp(LocalDate fecha);

    @Query(value = "select r.name_area, count(a.id_app) \n" +
            " from Area r\n" +
            " inner join App a\n" +
            " on r.id_area=a.id_area\n" +
            " group by r.name_area\n",nativeQuery = true)
    public List<String[]> quantityAppByArea();

    @Query(value = "select r.name_area, sum(a.implementation_amount_app) \n" +
            " from Area r\n" +
            " inner join App a\n" +
            " on r.id_area=a.id_area\n" +
            " group by r.name_area\n",nativeQuery = true)
    public List<String[]> amountAppByArea();
}
