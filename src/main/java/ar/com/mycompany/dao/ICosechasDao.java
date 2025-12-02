package ar.com.mycompany.dao;

import ar.com.mycompany.entities.Cosechas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ICosechasDao extends JpaRepository<Cosechas, Integer> {
    @Query("select c from Cosechas c where c.fecha = ?1")
    public List<Cosechas> findByFecha (LocalDate fecha);
}
