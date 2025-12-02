package ar.com.mycompany.services;

import ar.com.mycompany.entities.Cultivos;
import ar.com.mycompany.entities.Plantaciones;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ICultivosService {

    List<Cultivos> list();
    List<Cultivos> getAll();
    List<Cultivos> findByDescrip(String descrip);
    Cultivos get(Integer id);
    void save(Cultivos entity);
    String delete(Cultivos entity);
    Page<Cultivos> findAll(Pageable pageable);
    List<Cultivos> findByPlantacion(Plantaciones plantacion);
}
