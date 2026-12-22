package library_managment.entity;

import jakarta.persistence.*;
import library_managment.baseEntity.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Categorys")
@Getter
@Setter
@NoArgsConstructor

public class Category extends BaseEntity {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private  Long id;
    @Column(nullable = false,unique = true,length = 100)
    private String name;
    @Column(length = 250)
    private String description ;
    @OneToMany(mappedBy = "category",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Book> books =new ArrayList<>();
}
