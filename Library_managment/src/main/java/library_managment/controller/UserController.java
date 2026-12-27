package library_managment.controller;

import jakarta.validation.Valid;
import library_managment.dto.requestDTO.IssueRecordRequestDTO;
import library_managment.dto.requestDTO.UserRequestDTO;
import library_managment.dto.responseDTO.BookResponseDTO;
import library_managment.dto.responseDTO.UserResponseDTO;
import library_managment.exception.alreadyException.AlreadyIssuedException;
import library_managment.exception.alreadyException.AlreadyReturnedException;
import library_managment.exception.notFoundException.BookNotAvailableException;
import library_managment.service.BookService;
import library_managment.service.IssueService;
import library_managment.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final BookService bookService;
    private final IssueService issueService;
    private final UserService userService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        UserResponseDTO user = userService.getByEmail(authentication.getName());
        model.addAttribute("user", user);
        return "user/dashboard";
    }

    @GetMapping("/books")
    public String listBooks(@RequestParam(required = false) String keyword, Model model) {
        List<BookResponseDTO> books = (keyword != null && !keyword.isBlank())
                ? bookService.search(keyword, null, null)
                : bookService.getAll();
        model.addAttribute("books", books);
        model.addAttribute("keyword", keyword);
        return "user/books";
    }

    @PostMapping("/books/{id}/issue")
    public String issueBook(@PathVariable Long id, Authentication authentication, RedirectAttributes redirectAttributes) {
        try {
            UserResponseDTO user = userService.getByEmail(authentication.getName());

            IssueRecordRequestDTO dto = new IssueRecordRequestDTO();
            dto.setUserId(user.getId());
            dto.setBookId(id);

            issueService.issueBook(dto);
            redirectAttributes.addFlashAttribute("successMessage", "Book issued successfully!");
            return "redirect:/user/issues";

        } catch (AlreadyIssuedException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "You have already issued this book. Please return it first.");
            return "redirect:/user/books";

        } catch (BookNotAvailableException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "This book is currently not available.");
            return "redirect:/user/books";
        }
    }

    @GetMapping("/issues")
    public String myIssues(Authentication authentication, Model model) {
        UserResponseDTO user = userService.getByEmail(authentication.getName());
        model.addAttribute("issues", issueService.getByUser(user.getId()));
        return "user/issues";
    }

    @PostMapping("/issues/{id}/return")
    public String returnBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            issueService.returnBook(id);
            redirectAttributes.addFlashAttribute("successMessage", "Book returned successfully!");
        } catch (AlreadyReturnedException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "This book is already returned.");
        }
        return "redirect:/user/issues";
    }

    @GetMapping("/profile")
    public String profilePage(Authentication authentication, Model model) {
        UserResponseDTO user = userService.getByEmail(authentication.getName());
        UserRequestDTO dto = new UserRequestDTO();
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());

        model.addAttribute("user", dto);
        model.addAttribute("userId", user.getId());
        return "user/profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@Valid @ModelAttribute("user") UserRequestDTO dto,
                                BindingResult result,
                                Authentication authentication) {
        if (result.hasErrors()) {
            return "user/profile";
        }
        UserResponseDTO current = userService.getByEmail(authentication.getName());
        userService.update(current.getId(), dto);

        return "redirect:/login?profileUpdated";
    }
}