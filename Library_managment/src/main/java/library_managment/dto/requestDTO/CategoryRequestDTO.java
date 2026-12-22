package library_managment.dto.requestDTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CategoryRequestDTO {
    @NotBlank(message = "Category name is required")
    @Size(max = 80, message = "Category name must be at most 80 characters")
    private String name;

    @Size(max = 255, message = "Description must be at most 255 characters")
    private String description;

}
