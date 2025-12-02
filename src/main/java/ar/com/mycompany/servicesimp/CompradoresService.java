package ar.com.mycompany.servicesimp;

import java.util.List;

import ar.com.mycompany.dao.ICompradoresDao;
import ar.com.mycompany.entities.Compradores;
import ar.com.mycompany.services.ICompradoresService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompradoresService implements ICompradoresService {

    @Autowired
    private ICompradoresDao entityDao;

    public List<Compradores> getAll() {
        return entityDao.findAll(Sort.by(Sort.Direction.ASC, "observacion"));
    }

    @Override
    public List<Compradores> findByName(String nombre) {
        return List.of();
    }

    public Page<Compradores> findAll(Pageable pageable) {
        return entityDao.findAll(PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(Sort.Direction.ASC, "observacion")));
    }

    @Override
    public Object findByObservacion(String trim) {
        return null;
    }

    public List<Compradores> finByObservacion(String observacion) {
        return entityDao.findByObservacion("%" + observacion + "%");
    }

    public Compradores get(Long id) {
        return entityDao.findById(id).orElse(null);
    }

    @Transactional
    public void save(Compradores entity) {
        entityDao.save(entity);
    }

    @Transactional
    public String delete(Compradores entity) {
        try {
            entityDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage().toString();
        }
    }
}
