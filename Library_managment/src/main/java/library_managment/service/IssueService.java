package library_managment.service;

import jakarta.transaction.Transactional;
import library_managment.dto.requestDTO.IssueRecordRequestDTO;
import library_managment.dto.responseDTO.IssueRecordResponseDTO;
import library_managment.entity.Book;
import library_managment.entity.IssueRecord;
import library_managment.entity.User;
import library_managment.exception.alreadyException.AlreadyIssuedException;
import library_managment.exception.alreadyException.AlreadyReturnedException;
import library_managment.exception.notFoundException.BookNotAvailableException;
import library_managment.exception.notFoundException.BookNotFoundException;
import library_managment.exception.notFoundException.IssueNotFoundException;
import library_managment.exception.notFoundException.UserNotFoundException;
import library_managment.mapper.IssueRecordMapper;
import library_managment.repositry.BookRepository;
import library_managment.repositry.IssueRecordRepository;
import library_managment.repositry.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IssueService {
    private  final IssueRecordRepository issueRecordRepository;
    private  final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final IssueRecordMapper issueRecordMapper;


    private IssueRecordResponseDTO toResponse(IssueRecord record) {
        IssueRecordResponseDTO response = issueRecordMapper.toResponse(record);
        if (record.getUser() != null) {
            response.setUserName(record.getUser().getName());
        }
        if (record.getBook() != null) {
            response.setBookTitle(record.getBook().getTitle());
        }
        return response;
    }

    @Transactional()
    public List<IssueRecordResponseDTO> getActiveIssues() {
        return issueRecordRepository.findByReturnedFalse()
                .stream()
                .map(this::toResponse)
                .toList();
    }
    @Transactional
    public List<IssueRecordResponseDTO> getByBook(Long bookId) {
        return issueRecordRepository.findByBookId(bookId)
                .stream()
                .map(this::toResponse)
                .toList();
    }
    @Transactional
    public List<IssueRecordResponseDTO> getAll() {
        return issueRecordRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public List<IssueRecordResponseDTO> getByUser(Long userId) {
        return issueRecordRepository.findByUserId(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public IssueRecordResponseDTO returnBook(Long issueId) {
        IssueRecord record = issueRecordRepository.findById(issueId)
                .orElseThrow(() -> new IssueNotFoundException("Issue record not found with id: " + issueId));

        if (record.isReturned()) {
            throw new AlreadyReturnedException("Book already returned for issue id: " + issueId);
        }

        LocalDate today = LocalDate.now();
        record.setReturnDate(today);

        if (today.isAfter(record.getDueDate())) {
            long lateDays = ChronoUnit.DAYS.between(record.getDueDate(), today);
            record.setFineAmount(BigDecimal.valueOf(lateDays * 5));
        }

        record.setReturned(true);

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);

        IssueRecord saved = issueRecordRepository.save(record);
        return toResponse(saved);
    }

    @Transactional
    public IssueRecordResponseDTO issueBook(IssueRecordRequestDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + dto.getUserId()));

        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + dto.getBookId()));

        if (book.getAvailableCopies() <= 0) {
            throw new BookNotAvailableException("Book is currently not available: " + book.getTitle());
        }

        issueRecordRepository.findByUserIdAndBookIdAndReturnedFalse(dto.getUserId(), dto.getBookId())
                .ifPresent(r -> {
                    throw new AlreadyIssuedException("User already has this book issued");
                });

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        IssueRecord record = new IssueRecord();
        record.setUser(user);
        record.setBook(book);
        record.setIssueDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(14));
        record.setReturned(false);
        record.setFineAmount(BigDecimal.ZERO);

        IssueRecord saved = issueRecordRepository.save(record);
        return toResponse(saved);
    }
}

