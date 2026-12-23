package library_managment.service;

import jakarta.transaction.TransactionScoped;
import jakarta.transaction.Transactional;
import library_managment.dto.requestDTO.CategoryRequestDTO;
import library_managment.dto.responseDTO.CategoryResponseDTO;
import library_managment.entity.Category;
import library_managment.exception.dublicateException.DuplicateCategoryException;
import library_managment.exception.notFoundException.CategoryNotFoundException;
import library_managment.mapper.CategoryMapper;
import library_managment.repositry.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository repository;
    private final CategoryMapper categoryMapper;
@Transactional
    public CategoryResponseDTO create(CategoryRequestDTO dto){
        if(repository.existsByName(dto.getName())){
            throw new DuplicateCategoryException("Category Already exist "+dto.getName());
        }
        Category category =categoryMapper.toEntity(dto);
        Category save =repository.save(category);
        return categoryMapper.toResponse(save);
    }
    @Transactional
    public List<CategoryResponseDTO>  getAll(){
    return repository.findAll().stream().map(categoryMapper::toResponse).toList();
    }

    @TransactionScoped
    public CategoryResponseDTO getById(Long id){
    Category category=repository.findById(id).orElseThrow(()->new CategoryNotFoundException("Category Not Found"+id));
return categoryMapper.toResponse(category);
}
@Transactional
public  CategoryResponseDTO update(Long id, CategoryRequestDTO dto){

    Category category =repository.findById(id).orElseThrow(()->new CategoryNotFoundException("Category not found with id"+id));
if(!category.getName().equals(dto.getName())
&&repository.existsByName(dto.getName())
){
    throw new DuplicateCategoryException("Category already exists with nam"+dto.getName());
}
    category.setName(dto.getName());
    category.setDescription(dto.getDescription());
    Category updated = repository.save(category);
    return categoryMapper.toResponse(updated);
}
@Transactional
    public void delete(Long id){
    if(!repository.existsById(id)){
        throw  new CategoryNotFoundException("Category not found with id: " + id);
  }
    repository.deleteById(id);
}
}
