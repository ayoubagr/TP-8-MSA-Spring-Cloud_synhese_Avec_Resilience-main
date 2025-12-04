package ma.formations.spring.rest.dao;

import ma.formations.spring.rest.service.modele.Emp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmpRepository extends JpaRepository<Emp, Long> {

    List<Emp> findBySalaire(Double salary);
    List<Emp> findByFonction(String designation);
    List<Emp> findBySalaireAndFonction(Double salary, String fonction);
    List<Emp> findByFirstName(String name);

    @Query("SELECT e FROM Emp e WHERE e.salaire = (SELECT MAX(ee.salaire) FROM Emp ee)")
    Emp getEmpHavaingMaxSalary();
}
