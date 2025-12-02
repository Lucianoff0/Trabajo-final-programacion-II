package ar.com.mycompany.services;

import ar.com.mycompany.entities.Lotes;
import ar.com.mycompany.entities.Plantaciones;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ILotesService {

    List<Lotes> list();
    List<Lotes> getAll();
    List<Lotes> findByDescrip(String descrip);
    Lotes get(Integer id);
    void save(Lotes entity);
    String delete(Lotes entity);
    Page<Lotes> findAll(Pageable pageable);
    List<Lotes> findByPlantacion(Plantaciones plantacion);
}
