package ar.com.mycompany.controller;

import ar.com.mycompany.entities.Cosechas;
import ar.com.mycompany.services.ICosechasService;
import ar.com.mycompany.utiles.PageWrapper;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Controller
public class CosechasController {

    @Autowired
    ICosechasService entityService;

    @RequestMapping(value = "/cosechas", method = RequestMethod.GET)
    public String list(Model model, Pageable pageable) {
        Page<Cosechas> cosechasPage = entityService.findAll(pageable);
        PageWrapper<Cosechas> page = new PageWrapper<Cosechas>(cosechasPage, "/cosechas");
        model.addAttribute("entities", page.getContent());
        model.addAttribute("page", page);
        model.addAttribute("entity", new Cosechas());
        return "cosechas/index";
    }

    @GetMapping("/refresh")
    public String refresh() {
        return "redirect:/cosechas";
    }

    @PostMapping("/search")
    public String search(Model model, Cosechas entity) {
        if (entity.getFecha() == null) {
            return refresh();
        }
        model.addAttribute("entities", entityService.findByFecha(entity.getFecha()));
        model.addAttribute("entity", new Cosechas());
        model.addAttribute("page", null);
        return "cosechas/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("entity", new Cosechas());
        return "cosechas/edit";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("entity", entityService.get(id));
        return "cosechas/edit";
    }

    @RequestMapping(value = "cosechas", method = RequestMethod.POST)
    public String save(Model model, @Validated Cosechas entity) {
        if (entity.getFecha() == null) {
            model.addAttribute("message", "Fecha Incorrecta");
            model.addAttribute("entity", entity);
            return "cosechas/edit";
        }

        entityService.save(entity);
        return "redirect:/cosechas";
    }

    @RequestMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, Model model, Pageable pageable) {
        try {
            Cosechas entity = entityService.get(id);
            entityService.delete(entity);
            return "redirect:/cosechas";
        } catch (Exception e) {
            model.addAttribute("message", "Error: " + e.getMessage());
            Page<Cosechas> cosechasPage = entityService.findAll(pageable);
            PageWrapper<Cosechas> page = new PageWrapper<Cosechas>(cosechasPage, "/cosechas");
            model.addAttribute("entities", page.getContent());
            model.addAttribute("page", page);
            model.addAttribute("entity", new Cosechas());
            return "cosechas/index";
        }
    }
}
