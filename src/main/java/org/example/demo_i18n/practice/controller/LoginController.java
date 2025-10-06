package org.example.demo_i18n.practice.controller;

import org.example.demo_i18n.practice.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/practice")
public class LoginController {
    @GetMapping("/login")
    public String showLoginForm(@RequestParam(
                                        value = "lang",
                                        required = false,
                                        defaultValue = "en"
    ) String lang, Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("lang", lang);
        return "practice/login";
    }

    @PostMapping("/doLogin")
    public ModelAndView login(@ModelAttribute User user) {
        ModelAndView modelAndView = new ModelAndView("/practice/dashboard");
        modelAndView.addObject("user", user);
        return modelAndView;
    }
}
