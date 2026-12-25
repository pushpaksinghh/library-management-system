package library_managment.service;

import jakarta.transaction.Transactional;
import library_managment.dto.requestDTO.UserRequestDTO;
import library_managment.dto.responseDTO.UserResponseDTO;
import library_managment.entity.Role;
import library_managment.entity.User;
import library_managment.exception.dublicateException.DuplicateEmailException;
import library_managment.exception.notFoundException.UserNotFoundException;
import library_managment.mapper.UserMapper;
import library_managment.repositry.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
private final UserRepository repository;
private final PasswordEncoder passwordEncoder;
private final UserMapper userMapper;

@Transactional
public List<UserResponseDTO> getAll(){
    return repository.findAll().stream().map(userMapper::toResponse).toList();
}
@Transactional
public UserResponseDTO getById(Long id){
    User user =repository.findById(id).orElseThrow(()-> new UserNotFoundException("user not found"));
    return userMapper.toResponse(user);
}
@Transactional
    public void delete(Long id){
    if(!repository.existsById(id)){
        throw new UserNotFoundException("user not found"+id);
    }
    repository.deleteById(id);
}

@Transactional
    public UserResponseDTO create(UserRequestDTO dto){
    if(repository.findByEmail(dto.getEmail()).isPresent()){
        throw new DuplicateEmailException("email already exist "+ dto.getEmail());
    }
    User user =userMapper.toEntity(dto);
    user.setPassword(passwordEncoder.encode(dto.getPassword()));
    user.setRole(Role.USER);
    User save = repository.save(user);
    return userMapper.toResponse(save);
}
    @Transactional
    public UserResponseDTO update(Long id, UserRequestDTO dto) {
        User user = repository.findById(id)

                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));


        if (!user.getEmail().equals(dto.getEmail())
                && repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already registered: " + dto.getEmail());
        }

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        User updated = repository.save(user);
        return userMapper.toResponse(updated);
    }
    @Transactional
    public UserResponseDTO getByEmail(String email) {
        User user = repository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));
        return userMapper.toResponse(user);
    }
}
