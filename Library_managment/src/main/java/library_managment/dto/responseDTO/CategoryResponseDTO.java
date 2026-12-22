package library_managment.dto.responseDTO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class CategoryResponseDTO {
    private Long id;
    private String name;
    private String description;

}
