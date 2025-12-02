package ar.com.mycompany.servicesimp;

import java.util.List;

import ar.com.mycompany.dao.ICosechasDao;
import ar.com.mycompany.entities.Cosechas;
import ar.com.mycompany.services.ICosechasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CosechasService implements ICosechasService {

    @Autowired
    private ICosechasDao entityDao;

    public List<Cosechas> getAll() {
        return entityDao.findAll(Sort.by(Sort.Direction.ASC, "fecha"));
    }

    public Page<Cosechas> findAll(Pageable pageable) {
        return entityDao.findAll(PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(Sort.Direction.ASC, "fecha")));
    }

    public List<Cosechas> findByFecha(java.time.LocalDate fecha) {
        return entityDao.findByFecha(fecha);
    }

    public Cosechas get(Integer id) {
        return entityDao.findById(id).orElse(null);
    }

    @Transactional
    public void save(Cosechas entity) {
        entityDao.save(entity);
    }

    @Transactional
    public String delete(Cosechas entity) {
        try {
            entityDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage().toString();
        }
    }
}
