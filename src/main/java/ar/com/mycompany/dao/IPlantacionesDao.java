package ar.com.mycompany.dao;

import ar.com.mycompany.entities.Plantaciones;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface IPlantacionesDao extends JpaRepository<Plantaciones, Integer> {

    Page<Plantaciones> findAll (Pageable pageable);
}
