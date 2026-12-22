package library_managment.dto.requestDTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class BookRequestDTO {
    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must be at most 200 characters")
    private String title;

    @NotBlank(message = "Author is required")
    @Size(max = 150, message = "Author must be at most 150 characters")
    private String author;

    @NotBlank(message = "ISBN is required")
    @Pattern(regexp = "^(\\d{10}|\\d{13})$", message = "ISBN must be 10 or 13 digits")
    private String isbn;

    @NotNull(message = "category is required")
    private Long categoryId;

    @NotNull(message = "Total copies is required")
    @Min(value = 1, message = "At least 1 copy is required")
    private Integer totalCopies;

    @Size(max = 255, message = "Cover image URL too long")
    private String coverImageUrl;
}
