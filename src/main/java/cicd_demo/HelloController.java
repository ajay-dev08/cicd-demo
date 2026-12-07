package cicd_demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Welcome to CI/CD Pipeline! Application deployed successfully.";
    }

    @GetMapping("/health")
    public String health() {
        return "Application is healthy!";
    }
}