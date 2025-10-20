package com.example.lab5.controller;

import com.example.lab5.entity.ApplicationRequest;
import com.example.lab5.entity.Course;
import com.example.lab5.entity.Operator;
import com.example.lab5.repository.ApplicationRequestRepository;
import com.example.lab5.repository.CourseRepository;
import com.example.lab5.repository.OperatorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ApplicationRequestController {

    private final ApplicationRequestRepository requestRepo;
    private final OperatorRepository operatorRepo;
    private final CourseRepository courseRepo;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("requests", requestRepo.findAll());
        model.addAttribute("courses", courseRepo.findAll());
        model.addAttribute("page", "requests");
        return "index";
    }


    @PostMapping("/requests/add")
    public String addRequest(@RequestParam String userName,
                             @RequestParam String phone,
                             @RequestParam(required = false) String commentary,
                             @RequestParam Long courseId) {

        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid course ID"));

        ApplicationRequest request = new ApplicationRequest();
        request.setUserName(userName);
        request.setPhone(phone);
        request.setCommentary(commentary);
        request.setHandled(false);
        request.setCourse(course);

        requestRepo.save(request);
        return "redirect:/";
    }


    @GetMapping("/process/{id}")
    public String processRequest(@PathVariable Long id, Model model) {
        ApplicationRequest req = requestRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid request ID: " + id));

        model.addAttribute("request", req);
        model.addAttribute("operators", operatorRepo.findAll());
        return "assignOperators";
    }

    @PostMapping("/assign/{id}")
    public String assignOperators(@PathVariable Long id, @RequestParam(required = false) List<Long> operatorIds) {
        ApplicationRequest req = requestRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid request ID: " + id));

        if (operatorIds != null && !operatorIds.isEmpty()) {
            List<Operator> selected = operatorRepo.findAllById(operatorIds);
            req.setOperators(selected);
            req.setHandled(true);
            requestRepo.save(req);
        }

        return "redirect:/";
    }

    @PostMapping("/remove-operator/{requestId}/{operatorId}")
    public String removeOperator(@PathVariable Long requestId, @PathVariable Long operatorId) {
        ApplicationRequest req = requestRepo.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid request ID: " + requestId));

        req.getOperators().removeIf(op -> op.getId().equals(operatorId));

        if (req.getOperators().isEmpty()) {
            req.setHandled(false);
        }

        requestRepo.save(req);
        return "redirect:/";
    }

    @PostMapping("/requests/delete/{id}")
    public String deleteRequest(@PathVariable Long id) {
        requestRepo.deleteById(id);
        return "redirect:/";
    }
}
