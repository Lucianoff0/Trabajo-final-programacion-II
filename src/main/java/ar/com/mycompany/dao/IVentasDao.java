package ar.com.mycompany.dao;

import ar.com.mycompany.entities.Ventas;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IVentasDao extends JpaRepository<Ventas, Integer> {
    Page<Ventas> findAll (Pageable pageable);
}
