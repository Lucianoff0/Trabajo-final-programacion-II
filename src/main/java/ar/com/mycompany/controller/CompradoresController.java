package ar.com.mycompany.controller;

import ar.com.mycompany.entities.Compradores;
import ar.com.mycompany.services.ICompradoresService;
import ar.com.mycompany.utiles.PageWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CompradoresController {

    @Autowired
    ICompradoresService entityService;

    @RequestMapping(value = "/compradores", method = RequestMethod.GET)
    public String list(Model model, Pageable pageable) {
        Page<Compradores> centroPage = entityService.findAll(pageable);
        PageWrapper<Compradores> page = new PageWrapper<Compradores>(centroPage, "/compradores");
        model.addAttribute("entities", page.getContent());
        model.addAttribute("page", page);
        model.addAttribute("entity", new Compradores());
        return "../compradores/index";
    }

    @RequestMapping("compradores/refresh")
    public String refresh() {
        return "redirect:/compradores";
    }

    @RequestMapping(value = "compradores/search", method = RequestMethod.POST)
    public String search(Model model, Compradores entity) {
        if (entity.getObservacion().equals("")) {
            return refresh();
        }
        model.addAttribute("entities", entityService.findByName(entity.getObservacion()));
        model.addAttribute("entity", new ar.com.mycompany.entities.Compradores());
        model.addAttribute("page", null);
        return "../compradores/index";
    }

    @RequestMapping("compradores/create/{id}")
    public String create(@PathVariable Long id, Model model) {
        model.addAttribute("entity", new ar.com.mycompany.entities.Compradores());
        return "../compradores/edit";
    }

    @RequestMapping("compradores/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("entity", entityService.get(id));
        return "../compradores/edit";
    }

    @RequestMapping(value = "compradores", method = RequestMethod.POST)
    public String save(Model model, @Validated ar.com.mycompany.entities.Compradores entity) {
        if (entity.getObservacion().equals("")) {
            model.addAttribute("message", "Observación Incorrecta");
            model.addAttribute("entity", entity);
            return "../compradores/edit";
        }

        entityService.save(entity);
        return "redirect:/compradores";
    }

    @RequestMapping("compradores/delete/{id}")
    public String delete(@PathVariable Long id, Model model, Pageable pageable) {
        try {
            Compradores entity = entityService.get(id);
            entityService.delete(entity);
            return "redirect:/compradores";
        } catch (Exception e) {
            model.addAttribute("message", e.getMessage().toString());
            Page<Compradores> centroPage = entityService.findAll(pageable);
            PageWrapper<Compradores> page = new PageWrapper<Compradores>(centroPage, "/compradores");
            model.addAttribute("entities", page.getContent());
            model.addAttribute("page", page);
            model.addAttribute("entity", new Compradores());
            return "../compradores/index";
        }
    }

}

