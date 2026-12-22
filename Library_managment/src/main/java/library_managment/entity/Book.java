package library_managment.entity;

import jakarta.persistence.*;
import library_managment.baseEntity.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Books")
@Getter
@Setter
@NoArgsConstructor

public class Book extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false,length = 20)
    private String author ;
    @Column(nullable = false,unique = true,length = 20)
    private  String isbn;
    @Column(nullable = false)
    private Integer totalCopies;

    private Integer availableCopies;
    @Column(length = 255)
    private String coverImageUrl;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "category_id")
private  Category category;

@OneToMany(mappedBy = "book",cascade = CascadeType.ALL,orphanRemoval = true)
private List<IssueRecord> issueRecords =new ArrayList<>();

}
