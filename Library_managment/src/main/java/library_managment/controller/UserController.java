package library_managment.controller;

import library_managment.dto.requestDTO.IssueRecordRequestDTO;
import library_managment.dto.responseDTO.BookResponseDTO;
import library_managment.dto.responseDTO.UserResponseDTO;
import library_managment.service.BookService;
import library_managment.service.IssueService;
import library_managment.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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
    public String issueBook(@PathVariable Long id, Authentication authentication) {
        UserResponseDTO user = userService.getByEmail(authentication.getName());

        IssueRecordRequestDTO dto = new IssueRecordRequestDTO();
        dto.setUserId(user.getId());
        dto.setBookId(id);

        issueService.issueBook(dto);
        return "redirect:/user/issues";
    }


    @GetMapping("/issues")
    public String myIssues(Authentication authentication, Model model) {
        UserResponseDTO user = userService.getByEmail(authentication.getName());
        model.addAttribute("issues", issueService.getByUser(user.getId()));
        return "user/issues";
    }

    @PostMapping("/issues/{id}/return")
    public String returnBook(@PathVariable Long id) {
        issueService.returnBook(id);
        return "redirect:/user/issues";
    }
}
