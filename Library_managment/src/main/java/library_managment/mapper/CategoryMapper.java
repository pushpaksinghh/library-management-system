package library_managment.mapper;

import library_managment.dto.requestDTO.CategoryRequestDTO;
import library_managment.dto.responseDTO.CategoryResponseDTO;
import library_managment.entity.Category;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {
    private final ModelMapper modelMapper;

    public CategoryMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Category toEntity (CategoryRequestDTO dto){
        return modelMapper.map(dto,Category.class);
    }
    public CategoryResponseDTO toResponse(Category category){
        return modelMapper.map(category,CategoryResponseDTO.class);
    }
}
