package org.java.progetti.java.spring.chef_on_demand.controller;

import org.java.progetti.java.spring.chef_on_demand.model.*;
import org.java.progetti.java.spring.chef_on_demand.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

public class ChefController {

    @Autowired ChefRepository chefRepository;
    @Autowired PiattoRepository piattoRepository;
    @Autowired MessaggioRepository messaggioRepository;
    @Autowired MenuRepository menuRepository;


    @GetMapping("/")
    public String indexChef(Model model) {
        model.addAttribute("chefs", chefRepository.findAll());
        model.addAttribute("piatti", piattoRepository.findAll());
        model.addAttribute("menu", menuRepository.findAll());
        return "index";
    }

    @GetMapping("/show/{id}")
    public String showChef(@PathVariable Long id, Model model) {
        Chef chef = chefRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Chef non trovato con id: " + id));
        model.addAttribute("chef", chef);
        model.addAttribute("piatti", piattoRepository.findByChef(chef));
        model.addAttribute("menu", menuRepository.findByChef_Id(id));
        model.addAttribute("messaggi", messaggioRepository.findByChef_IdOrderByDataInvioDesc(id));
        return "chef/show";
    }

    @GetMapping("/create")
    public String createChefForm(Model model) {

        model.addAttribute("chef", new Chef());
        
        chefRepository.save(new Chef());
        return "chef/create";
    }


}
