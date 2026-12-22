package library_managment.mapper;

import library_managment.dto.requestDTO.UserRequestDTO;
import library_managment.dto.responseDTO.UserResponseDTO;
import library_managment.entity.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    private final ModelMapper modelMapper;

    public UserMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public User toEntity (UserRequestDTO dto){
        return modelMapper.map(dto,User.class);
    }
    public UserResponseDTO toResponse(User user){
        return modelMapper.map(user,UserResponseDTO.class);
    }
}
