package org.example.Controller;


import org.example.Entity.Equipment;
import org.example.Repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/web")
public class EquipmentWebController {

   @Autowired
   private EquipmentRepository equipmentRepository;

    // Главная страница (при открытии localhost:8080)
    @GetMapping("/")
    public String index() {
        return "index";  // → templates/index.html
    }

   @GetMapping("/equipmentAdd")
   public String showAddForm(Model model){
       model.addAttribute("equipment", new Equipment());
               return "equipmentAdd";
   }



    // Показать список оборудования (с поиском по имени)
    @GetMapping("/equipments")
    public String getAllEquipment(
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "number", required = false) String number,
            Model model) {

        List<Equipment> equipments;

        // Если есть поисковый запрос — фильтруем по имени
        if (name != null && !name.trim().isEmpty()) {
            equipments = equipmentRepository.findByNameContainingIgnoreCase(name);
            model.addAttribute("nameTerm", name);
        } else if (number != null && !number.trim().isEmpty()) {
            equipments = equipmentRepository.findByNumberContainingIgnoreCase(number);
            model.addAttribute("numberTerm", number);
        } else{
            // Иначе показываем всё
            equipments = equipmentRepository.findAll();
        }

        model.addAttribute("equipments", equipments);
        return "equipments";
    }

   @PostMapping("/equipmentAdd")
    public String equipmentAdd(@ModelAttribute Equipment equipment){
         equipmentRepository.save(equipment);
         return "redirect:/web/equipments";
   }
}
