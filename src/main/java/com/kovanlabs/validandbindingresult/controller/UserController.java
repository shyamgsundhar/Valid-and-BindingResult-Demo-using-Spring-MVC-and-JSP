package com.kovanlabs.validandbindingresult.controller;

import com.kovanlabs.validandbindingresult.model.UserModel;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {
    @GetMapping("/userform")
    public String userForm(Model model) {
        model.addAttribute("user", new UserModel());
        return "userform";
    }
    @PostMapping("/submitform")
    public String submitForm(@Valid @ModelAttribute("user") UserModel userModel,
                             BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "userform";
        }
        return "success";
    }
}