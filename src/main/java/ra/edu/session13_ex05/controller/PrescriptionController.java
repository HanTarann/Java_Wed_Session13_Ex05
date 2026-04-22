package ra.edu.session13_ex05.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.edu.session13_ex05.model.entity.Prescription;
import ra.edu.session13_ex05.service.PrescriptionService;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService service;

    // ================== LIST ==================
    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", this.service.getAll());
        return "prescription/list";
    }

    // ================== FORM ==================
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "prescription/form";
    }

    // ================== SAVE ==================
    @PostMapping("/save")
    public String save(@ModelAttribute Prescription p, Model model) {
        try {
            this.service.save(p);
            return "redirect:/prescriptions";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("prescription", p);
            return "prescription/form";
        }
    }

    // ================== DELETE ==================
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        this.service.delete(id);
        return "redirect:/prescriptions";
    }

    // ================== SEARCH ==================
    @GetMapping("/search")
    public String search(@RequestParam String code, Model model) {
        model.addAttribute("list", this.service.search(code));
        return "prescription/list";
    }
}