package library_managment.entity;

import jakarta.persistence.*;
import library_managment.baseEntity.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "issue_records")
public class IssueRecord extends BaseEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
@Column(nullable = false)
private LocalDate issueDate ;

    @Column(nullable = false)
    private LocalDate dueDate;
    private LocalDate returnDate;

    @Column(nullable = false)
    private boolean returned = false;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal fineAmount = BigDecimal.ZERO;

@ManyToOne (fetch = FetchType.LAZY)
@JoinColumn(name = "user_id",nullable = false)
    private User user;
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "book_id",nullable = false)
private Book book;

}
