package org.example.demo_i18n.exercise.controller;

import org.example.demo_i18n.exercise.exception.DuplicateEmailException;
import org.example.demo_i18n.exercise.model.Customers;
import org.example.demo_i18n.exercise.service.ICustomersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/exercise/customers")
public class CustomersController {
    @Autowired
    private ICustomersService customersService;

    @GetMapping("")
    public String index(Model model) {
        List<Customers> customersList = customersService.findAll();
        model.addAttribute("customers", customersList);
        return "exercise/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("customer", new Customers());
        return "exercise/create";
    }

    @PostMapping("/save")
    public String save(Customers customer) throws DuplicateEmailException {
        customersService.save(customer);
        return "redirect:/exercise/customers";
    }

    @GetMapping("/{id}/edit")
    public String update(@PathVariable("id") Long id, Model model) {
        model.addAttribute("customer", customersService.findById(id));
        return "exercise/update";
    }

    @PostMapping("/update")
    public String update(Customers customer) throws DuplicateEmailException {
        customersService.save(customer);
        return "redirect:/exercise/customers";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id, Model model) {
        model.addAttribute("customer", customersService.findById(id));
        return "exercise/delete";
    }

    @PostMapping("/delete")
    public String delete(Customers customer, RedirectAttributes redirectAttributes) {
        customersService.remove(customer.getId());
        redirectAttributes.addFlashAttribute("success", "Removed customer successfully!");
        return "redirect:/exercise/customers";
    }

    @GetMapping("/{id}/view")
    public String view(@PathVariable("id") Long id, Model model) {
        model.addAttribute("customer", customersService.findById(id));
        return "exercise/view";
    }

    @ExceptionHandler(DuplicateEmailException.class)
    public ModelAndView showInputNotAcceptable() {
        return new ModelAndView("/exercise/inputs-not-acceptable");
    }
}