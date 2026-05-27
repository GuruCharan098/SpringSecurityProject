package SecurityDemo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProjectController {
        @GetMapping("/login")
        public String login() {
        	return "login";
        }
        
        @GetMapping("/home")
        public String home() {
        	return "home";
        }
}
