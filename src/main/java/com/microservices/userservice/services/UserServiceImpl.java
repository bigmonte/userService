package com.microservices.userservice.services;

import com.microservices.userservice.dto.UserRegistrationDTO;
import com.microservices.userservice.dto.UserResponseDTO;
import com.microservices.userservice.entities.User;
import com.microservices.userservice.exceptions.AccountDeletedSuccesfull;
import com.microservices.userservice.exceptions.EmailAlreadyExistException;
import com.microservices.userservice.exceptions.InvalidEmailException;
import com.microservices.userservice.exceptions.RequiredFieldException;
import com.microservices.userservice.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User createUser(UserRegistrationDTO dto) {
        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            throw new RequiredFieldException("Il campo email è obbligatorio");
        }
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new RequiredFieldException("Il campo password è obbligatorio");
        }
        if (!isValidMail(dto.getEmail())) {
            throw new InvalidEmailException("Formato email non valido");
        }
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new EmailAlreadyExistException("Email già registrata");
        }

        // Creazione entity
        User user = new User();
        user.setName(dto.getFirstName());
        user.setSurname(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());

        return userRepository.save(user);
    }

    public User authenticate(String email, String rawPassword) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email non trovata"));

        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new RuntimeException("Password errata");
        }

        return user;
    }

    @Override
    public boolean verifyEmailUser(String emailCheck) {
        Optional<User> userOpt = userRepository.findByEmail(emailCheck);
        return userOpt.isPresent();
    }

    @Override
    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
        throw new AccountDeletedSuccesfull("Account eliminato correttamente");
    }

    @Override
    public boolean isValidMail(String validFormat) {
        return validFormat != null && validFormat.contains("@") && validFormat.contains(".");
    }
    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponseDTO(
                        user.getId(),
                        user.getName(),
                        user.getSurname(),
                        user.getEmail(),
                        user.getRole()
                ))
                .toList();
    }
    @Override
    public UserResponseDTO getUserById(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found + " + id));

        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getSurname(),
                user.getEmail(),
                user.getRole()
        );
    }
}