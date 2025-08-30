package com.student.feedback;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller // <-- Is this annotation here?
public class FeedbackController {

    @Autowired
    private FeedbackRepository feedbackRepository;

    // Handles: http://localhost:8080/
    @GetMapping("/") // <-- Do you have this exact mapping?
    public String redirectToFeedbackForm() {
        return "redirect:/feedback";
    }

    // Handles: http://localhost:8080/feedback
    @GetMapping("/feedback") // <-- And this one?
    public String showFeedbackForm() {
        return "feedback-form";
    }

    // Handles the form submission
    @PostMapping("/submitFeedback")
    public String submitFeedback(@RequestParam String studentName, @RequestParam String feedbackText) {
        Feedback newFeedback = new Feedback();
        newFeedback.setStudentName(studentName);
        newFeedback.setFeedbackText(feedbackText);
        feedbackRepository.save(newFeedback);
        return "redirect:/view";
    }

    // Handles: http://localhost:8080/view
    @GetMapping("/view")
    public String viewFeedback(Model model) {
        model.addAttribute("feedbackList", feedbackRepository.findAll());
        return "view-feedback";
    }
}