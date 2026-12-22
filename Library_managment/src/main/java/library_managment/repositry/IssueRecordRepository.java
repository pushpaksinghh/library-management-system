package library_managment.repositry;

import library_managment.entity.IssueRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IssueRecordRepository extends JpaRepository<IssueRecord,Long> {
    List<IssueRecord> findByUserId(Long userId);
    List<IssueRecord> findByBookId(Long bookId);
    List<IssueRecord> findByReturnedFalse();
    Optional<IssueRecord> findByUserIdAndBookIdAndReturnedFalse(Long userId, Long bookId);
}
