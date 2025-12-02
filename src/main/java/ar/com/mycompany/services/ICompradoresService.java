package ar.com.mycompany.services;

import ar.com.mycompany.entities.Compradores;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ICompradoresService {
    List<Compradores> getAll();
    List<Compradores> findByName(String nombre);
    Compradores get(Long id);
    void save(Compradores comprador);
    String delete(Compradores comprador);
    Page<Compradores> findAll(Pageable pageable);
    Object findByObservacion(String trim);
}
