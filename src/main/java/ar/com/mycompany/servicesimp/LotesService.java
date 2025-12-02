package ar.com.mycompany.servicesimp;

import ar.com.mycompany.dao.ILotesDao;
import ar.com.mycompany.entities.Lotes;
import ar.com.mycompany.entities.Plantaciones;
import ar.com.mycompany.services.ILotesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LotesService implements ILotesService {


    @Autowired
    private ILotesDao entityDao;


    @Override
    public List<Lotes> list() {
        return List.of();
    }

    public List<Lotes> getAll() {
        return entityDao.findAll(Sort.by(Sort.Direction.ASC, "descrip"));
    }

    public Page<Lotes> findAll(Pageable pageable) {
        return entityDao.findAll(PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(Sort.Direction.ASC, "descrip")));
    }

    @Override
    public List<Lotes> findByPlantacion(Plantaciones plantacion) {
        return List.of();
    }

    public List<Lotes> findByDescrip(String descrip) {
        return entityDao.findByDescrip("%" + descrip + "%");
    }

    public Lotes get(Integer id) {
        return entityDao.findById(id).orElse(null);
    }

    @Transactional
    public void save(Lotes entity) {
        entityDao.save(entity);

    }

    @Transactional
    public String delete(Lotes entity) {
        try {
            entityDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage().toString();
        }
    }
}
