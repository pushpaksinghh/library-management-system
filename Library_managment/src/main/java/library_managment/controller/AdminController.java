package library_managment.controller;

import jakarta.validation.Valid;
import library_managment.dto.requestDTO.BookRequestDTO;
import library_managment.dto.requestDTO.CategoryRequestDTO;
import library_managment.dto.responseDTO.BookResponseDTO;
import library_managment.dto.responseDTO.CategoryResponseDTO;
import library_managment.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
    private final FileStorageService fileStorageService;
    private final CategoryService categoryService;
    private final BookService bookService;
    private final UserService userService;
    private final IssueService issueService;

    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }

    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAll());
        return "admin/categories";
    }
    @GetMapping("/categories/new")
    public String showCategoryForm(Model model) {
        model.addAttribute("category", new CategoryRequestDTO());
        return "admin/category-form";
    }

    @GetMapping("/categories/{id}/edit")
    public String editCategoryForm(@PathVariable Long id, Model model) {
        CategoryResponseDTO category = categoryService.getById(id);
        CategoryRequestDTO dto = new CategoryRequestDTO();
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());

        model.addAttribute("category", dto);
        model.addAttribute("categoryId", id);
        return "admin/category-form";
    }

    @PostMapping("/categories/save")
    public String saveCategory(@Valid @ModelAttribute("category") CategoryRequestDTO dto,
                               BindingResult result,
                               @RequestParam(required = false) Long categoryId) {
        if (result.hasErrors()) {
            return "admin/category-form";
        }
        if (categoryId == null) {
            categoryService.create(dto);
        } else {
            categoryService.update(categoryId, dto);
        }
        return "redirect:/admin/categories";
    }
    @GetMapping("/categories/{id}/delete")
    public String deleteCategory(@PathVariable Long id) {
        categoryService.delete(id);
        return "redirect:/admin/categories";
    }

    @GetMapping("/books")
    public String listBooks(@RequestParam(required = false) String keyword, Model model) {
        List<BookResponseDTO> books = (keyword != null && !keyword.isBlank())
                ? bookService.search(keyword, null, null)
                : bookService.getAll();
        model.addAttribute("books", books);
        model.addAttribute("keyword", keyword);
        return "admin/books";
    }

    @GetMapping("/books/new")
    public String showBookForm(Model model) {
        model.addAttribute("book", new BookRequestDTO());
        model.addAttribute("categories", categoryService.getAll());
        return "admin/book-form";
    }

    @GetMapping("/books/{id}/edit")
    public String editBookForm(@PathVariable Long id, Model model) {
        BookResponseDTO book = bookService.getByID(id);
        BookRequestDTO dto = new BookRequestDTO();
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setIsbn(book.getIsbn());
        dto.setCategoryId(book.getCategoryId());
        dto.setTotalCopies(book.getTotalCopies());
        dto.setCoverImageUrl(book.getCoverImageUrl());
        model.addAttribute("book", dto);
        model.addAttribute("bookId", id);
        model.addAttribute("categories", categoryService.getAll());
        return "admin/book-form";
    }
    @PostMapping("/books/save")
    public String saveBook(@Valid @ModelAttribute("book") BookRequestDTO dto,
                           BindingResult result,
                           @RequestParam(required = false) Long bookId,
                           Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "admin/book-form";
        }
        if (bookId == null) {
            bookService.create(dto);
        } else {
            bookService.update(bookId, dto);
        }
        return "redirect:/admin/books";
    }
    @GetMapping("/books/{id}/delete")
    public String deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/admin/books";
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getAll());
        return "admin/users";
    }

    @GetMapping("/issues")
    public String listIssues(Model model) {
        model.addAttribute("issues", issueService.getAll());
        return "admin/issues";
    }

    @PostMapping("/books/save")
    public String saveBook(@Valid @ModelAttribute("book") BookRequestDTO dto,
                           BindingResult result,
                           @RequestParam(required = false) Long bookId,
                           @RequestParam("coverFile") MultipartFile coverFile,
                           Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "admin/book-form";
            if (coverFile != null && !coverFile.isEmpty()) {
                String url = fileStorageService.save(coverFile);
                dto.setCoverImageUrl(url);
            }

            if (bookId == null) {
                bookService.create(dto);
            } else {
                bookService.update(bookId, dto);
            }
            return "redirect:/admin/books";
        }
        }

}
