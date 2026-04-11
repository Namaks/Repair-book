package com.example.Controller;
import com.example.Entity.Equipment;
import com.example.Repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/web"})
public class EquipmentWebController {
    @Autowired
    private EquipmentRepository equipmentRepository;

    public EquipmentWebController() {
    }

    @GetMapping({"/"})
    public String index() {
        return "index";
    }

    @GetMapping({"/equipmentAdd"})
    public String showAddForm(Model model) {
        model.addAttribute("equipment", new Equipment());
        return "equipmentAdd";
    }

    @GetMapping({"/equipments"})
    public String getAllEquipment(Model model) {
        model.addAttribute("equipments", this.equipmentRepository.findAll());
        return "equipments";
    }

    @PostMapping({"/equipmentAdd"})
    public String equipmentAdd(@ModelAttribute Equipment equipment) {
        this.equipmentRepository.save(equipment);
        return "redirect:/web/equipments";
    }
}