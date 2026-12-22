package library_managment.mapper;


import library_managment.dto.requestDTO.BookRequestDTO;
import library_managment.dto.responseDTO.BookResponseDTO;
import library_managment.entity.Book;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    private final ModelMapper modelMapper;

    public BookMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Book toEntity(BookRequestDTO dto){
        return modelMapper.map(dto,Book.class);
    }

    public BookResponseDTO toResponseDTO(Book book){
        return modelMapper.map(book,BookResponseDTO.class);
    }
}
