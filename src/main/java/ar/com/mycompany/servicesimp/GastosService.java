package ar.com.mycompany.servicesimp;

import ar.com.mycompany.dao.IGastosDao;
import ar.com.mycompany.entities.Gastos;
import ar.com.mycompany.services.IGastosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GastosService implements IGastosService {
    @Autowired
    private IGastosDao entityDao;

    public List<Gastos> getAll() {
        return entityDao.findAll(Sort.by(Sort.Direction.ASC, "fecha"));
    }

    public Page<Gastos> findAll(Pageable pageable) {
        return entityDao.findAll(PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(Sort.Direction.ASC, "fecha")));
    }


    public Gastos get(Integer id) {
        return entityDao.findById(id).orElse(null);
    }


    @Transactional
    public void save(Gastos entity) {
        //BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        entity.setFecha(entity.getFecha());
        entityDao.save(entity);

    }

    @Transactional
    public String delete(Gastos entity) {
        try {
            entityDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage().toString();
        }
    }
}
