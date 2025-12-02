package ar.com.mycompany.services;

import ar.com.mycompany.entities.Cosechas;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface ICosechasService{

    List<Cosechas> getAll();
    List<Cosechas> findByFecha(LocalDate fecha);
    Cosechas get(Integer id);
    void save(Cosechas entity);
    String delete(Cosechas entity);
    Page<Cosechas> findAll(Pageable pageable);
}
