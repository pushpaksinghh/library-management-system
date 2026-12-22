package library_managment.repositry;

import library_managment.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book,Long> {
    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByAuthorContainingIgnoreCase(String author);
    boolean existsByIsbn(String isbn);
    List<Book> findByCategoryName(String categoryName);
}
