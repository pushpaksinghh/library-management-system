package library_managment.controller;


import jakarta.validation.Valid;
import library_managment.dto.requestDTO.UserRequestDTO;
import library_managment.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@org.springframework.stereotype.Controller
@RequiredArgsConstructor

public class AuthController {
    private  final UserService userService;

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new UserRequestDTO());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") UserRequestDTO dto, BindingResult result) {
        if (result.hasErrors()) {
            return "register";
        }
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            result.rejectValue("password", "error", "Password is required");
            return "register";
        }
        userService.create(dto);
        return "redirect:/login?registered";
    }
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (isAdmin) {
            return "redirect:/admin/dashboard";
        }
        return "redirect:/user/dashboard";
    }

}



