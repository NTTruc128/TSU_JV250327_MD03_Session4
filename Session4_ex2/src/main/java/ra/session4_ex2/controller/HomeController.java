package ra.session4_ex2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller

public class HomeController {

    @RequestMapping("/greet")
    public String greet(@RequestParam("name") String name, Model model) {
        model.addAttribute("message",  name);
        return "greet";
    }
}
