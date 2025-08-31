package ra.session4_ex1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HelloController {
    @RequestMapping("/exercise1")
    public String exercise1() {
        return "exercise1";
    }
}
