package ar.com.mycompany.controller;

import ar.com.mycompany.entities.Cultivos;
import ar.com.mycompany.utiles.PageWrapper;
import ar.com.mycompany.services.ICultivosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Controller
public class CultivosController {

    @Autowired
    ICultivosService entityService;



    @RequestMapping(value = "/cultivos", method = RequestMethod.GET)
    public String list(Model model, Pageable pageable) {
        Page<Cultivos> centroPage = entityService.findAll(pageable);
        PageWrapper<Cultivos> page = new PageWrapper<Cultivos>(centroPage, "/cultivos");
        model.addAttribute("entities", page.getContent());
        model.addAttribute("page", page);
        model.addAttribute("entity", new Cultivos());
        return "../cultivos/index";
    }

    @RequestMapping("cultivos/refresh")
    public String refresh() {
        return "redirect:/cultivos";
    }

    @RequestMapping(value = "cultivos/search", method = RequestMethod.POST)
    public String search(Model model, Cultivos entity) {
        if (entity.getDescrip().equals("")) {
            return refresh();
        }
        model.addAttribute("entities", entityService.findByDescrip(entity.getDescrip()));
        model.addAttribute("entity", new ar.com.mycompany.entities.Cultivos());
        model.addAttribute("page", null);
        return "../cultivos/index";
    }

    @RequestMapping("cultivos/create/{id}")
    public String create(@PathVariable Integer id, Model model) {
        model.addAttribute("entity", new ar.com.mycompany.entities.Cultivos());
        return "../cultivos/edit";
    }

    @RequestMapping("cultivos/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("entity", entityService.get(id));
        return "../cultivos/edit";
    }

    @RequestMapping(value = "cultivos", method = RequestMethod.POST)
    public String save(Model model, @Validated ar.com.mycompany.entities.Cultivos entity) {
        if (entity.getDescrip().equals("")) {
            model.addAttribute("message", "Descripción Incorrecta");
            model.addAttribute("entity", entity);
            return "../cultivos/edit";
        }

        entityService.save(entity);
        return "redirect:/cultivos";
    }

    @RequestMapping("cultivos/delete/{id}")
    public String delete(@PathVariable Integer id, Model model, Pageable pageable) {
        try {
            Cultivos entity = entityService.get(id);
            entityService.delete(entity);
            return "redirect:/cultivos";
        } catch (Exception e) {
            model.addAttribute("message", e.getMessage().toString());
            Page<Cultivos> centroPage = entityService.findAll(pageable);
            PageWrapper<Cultivos> page = new PageWrapper<Cultivos>(centroPage, "/cultivos");
            model.addAttribute("entities", page.getContent());
            model.addAttribute("page", page);
            model.addAttribute("entity", new Cultivos());
            return "../cultivos/index";
        }
    }

}

