package library_managment.service;

import jakarta.transaction.Transactional;
import jakarta.validation.constraints.Max;
import library_managment.dto.requestDTO.BookRequestDTO;
import library_managment.dto.responseDTO.BookResponseDTO;
import library_managment.entity.Book;
import library_managment.entity.Category;
import library_managment.exception.dublicateException.DuplicateIsbnException;
import library_managment.exception.notFoundException.BookNotFoundException;
import library_managment.exception.notFoundException.CategoryNotFoundException;
import library_managment.exception.notFoundException.UserNotFoundException;
import library_managment.mapper.BookMapper;
import library_managment.repositry.BookRepository;
import library_managment.repositry.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class BookService {

    private final BookMapper bookMapper;
    private  final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;

    private BookResponseDTO responseDTO(Book book) {
        BookResponseDTO dto = bookMapper.toResponseDTO(book);
        if (book.getCategory() != null) {
            dto.setCategoryName(book.getCategory().getName());
            dto.setCategoryId(book.getCategory().getId()); // 👈 Ye line add karo
        }
        return dto;
    }
    @Transactional
    public List<BookResponseDTO>  getAll(){
      return bookRepository.findAll().stream().map(this::responseDTO).toList();
    }

    public BookResponseDTO getByID(Long id){
        Book book =bookRepository.findById(id).orElseThrow(()->new BookNotFoundException("user not found"));
        return responseDTO(book);
    }
    @Transactional
    public BookResponseDTO update(Long id, BookRequestDTO dto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));

        // ISBN duplicate check (agar naya ISBN purane se alag hai)
        if (!book.getIsbn().equals(dto.getIsbn()) && bookRepository.existsByIsbn(dto.getIsbn())) {
            throw new DuplicateIsbnException("Book already exists with ISBN: " + dto.getIsbn());
        }

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + dto.getCategoryId()));

        // Issued copies logic
        int issuedCopies = book.getTotalCopies() - book.getAvailableCopies();
        int newAvailableCopies = dto.getTotalCopies() - issuedCopies;

        if (newAvailableCopies < 0) {
            throw new IllegalArgumentException("Total copies cannot be less than currently issued copies (" + issuedCopies + ")");
        }

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        book.setCategory(category);
        book.setCoverImageUrl(dto.getCoverImageUrl());
        book.setTotalCopies(dto.getTotalCopies());
        book.setAvailableCopies(newAvailableCopies);

        Book updated = bookRepository.save(book);
        return responseDTO(updated);
    }

    public void delete(Long id){
        if(!bookRepository.existsById(id)){
            throw new BookNotFoundException("Book Not Found");
        }
        bookRepository.deleteById(id);
    }
    @Transactional
    public List<BookResponseDTO> search(String title, String author, String categoryName) {
        if ((title == null || title.isBlank())
                && (author == null || author.isBlank())
                && (categoryName == null || categoryName.isBlank())) {
            return getAll();
        }
        List<Book> books;
        if (title != null && !title.isBlank()) {
            books = bookRepository.findByTitleContainingIgnoreCase(title);
        } else if (author != null && !author.isBlank()) {
            books = bookRepository.findByAuthorContainingIgnoreCase(author);
        } else {
            books = bookRepository.findByCategoryName(categoryName);
        }
        return books.stream().map(this::responseDTO).toList();
    }

    @Transactional
    public BookResponseDTO create(BookRequestDTO dto) {
        if (bookRepository.existsByIsbn(dto.getIsbn())) {
            throw new DuplicateIsbnException("Book already exists with ISBN: " + dto.getIsbn());
        }

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + dto.getCategoryId()));

        Book book = bookMapper.toEntity(dto);
        book.setCategory(category);
        book.setAvailableCopies(dto.getTotalCopies()); // Naya book = saari copies available

        Book saved = bookRepository.save(book);
        return responseDTO(saved);
    }
}
