package ar.com.mycompany.servicesimp;

import ar.com.mycompany.dao.IPlantacionesDao;
import ar.com.mycompany.entities.Plantaciones;
import ar.com.mycompany.services.IPlantacionesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PlantacionesService implements IPlantacionesService {
    @Autowired
    private IPlantacionesDao entityDao;

    public List<Plantaciones> getAll() {
        return entityDao.findAll(Sort.by(Sort.Direction.ASC, "fecha"));
    }

    public Page<Plantaciones> findAll(Pageable pageable) {
        return entityDao.findAll(PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(Sort.Direction.ASC, "fecha")));
    }



    public Plantaciones get(Integer id) {
        return entityDao.findById(id).orElse(null);
    }

    @Transactional
    public void save(Plantaciones entity) {
        //BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        entity.setFecha(entity.getFecha());
        entityDao.save(entity);

    }

    @Transactional
    public String delete(Plantaciones entity) {
        try {
            entityDao.delete(entity);
            return null;
        } catch (Exception e) {
            return e.getMessage().toString();
        }
    }
}
