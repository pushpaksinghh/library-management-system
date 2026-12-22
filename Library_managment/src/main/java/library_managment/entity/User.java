package library_managment.entity;

import jakarta.persistence.*;
import library_managment.baseEntity.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "User Record")
public class User extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @Column(nullable = false ,length = 100)
    String name;
    @Column (nullable = false, unique = true,length = 200)
    String email;
    @Column(nullable = false)
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER;
    @OneToMany(mappedBy = "user" ,orphanRemoval = true,cascade = CascadeType.ALL)

private List<IssueRecord> issueRecords =new ArrayList<>();
}
