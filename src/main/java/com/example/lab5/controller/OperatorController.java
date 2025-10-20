package com.example.lab5.controller;

import com.example.lab5.entity.Operator;
import com.example.lab5.service.OperatorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/operators")
public class OperatorController {

    private final OperatorService operatorService;

    public OperatorController(OperatorService operatorService) {
        this.operatorService = operatorService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("operators", operatorService.getAllOperators());
        model.addAttribute("page", "operators");
        return "operators";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Operator operator) {
        operatorService.saveOperator(operator);
        return "redirect:/operators";
    }
}
