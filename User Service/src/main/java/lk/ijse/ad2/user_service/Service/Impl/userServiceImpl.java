package lk.ijse.ad2.user_service.Service.Impl;

import lk.ijse.ad2.user_service.Dto.authRequestDto;
import lk.ijse.ad2.user_service.Dto.UserDto;
import lk.ijse.ad2.user_service.Entity.User;
import lk.ijse.ad2.user_service.Repo.UserRepo;
import lk.ijse.ad2.user_service.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional; // Must be java.util.Optional

@Service
public class userServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepository;

    @Override
    public UserDto registerUser(UserDto userDto) {
        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new RuntimeException("Email address is already registered!");
        }

        User entity = new User(
                userDto.getFullName(),
                userDto.getEmail(),
                userDto.getPassword(),
                userDto.getPhoneNumber(),
                userDto.getRole()
        );

        User savedEntity = userRepository.save(entity);

        return new UserDto(
                savedEntity.getId(),
                savedEntity.getName(),
                savedEntity.getEmail(),
                null,
                savedEntity.getPhoneNumber(),
                savedEntity.getRole()
        );
    }

    @Override
    public String loginUser(authRequestDto authRequest) {
        Optional<User> userOptional = userRepository.findByEmail(authRequest.getEmail());

        if (userOptional.isEmpty()) {
            throw new RuntimeException("Invalid email or password");
        }

        User user = userOptional.get();

        if (!user.getPassword().equals(authRequest.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        return "Authentication successful for user: " + user.getEmail();
    }

    @Override
    public UserDto getUserProfile(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
        System.out.println(user.getName() + user.getEmail() + user.getPhoneNumber() + "==========================");

        return UserDto.builder()
                .fullName(user.getName())
                .email(user.getEmail())
                .password(null)
                .phoneNumber(user.getPhoneNumber())
                .role(user.getRole())
                .build();
    }

    @Override
    public UserDto updateUserProfile(Long id, UserDto userDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));

        user.setName(userDto.getFullName());
        user.setPhoneNumber(userDto.getPhoneNumber());
        if (userDto.getRole() != null) {
            user.setRole(userDto.getRole());
        }

        User updatedUser = userRepository.save(user);

        return UserDto.builder()
                .fullName(user.getName())
                .email(user.getEmail())
                .password(null)
                .phoneNumber(user.getPhoneNumber())
                .role(user.getRole())
                .build();
    }

    @Override
    public List<Object> getUserBookingHistory(Long id) {
        userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));

        return Collections.emptyList();
    }

    @Override
    public List<String> getUserLogs(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));

        List<String> logs = new ArrayList<>();
        logs.add("Account created for user: " + user.getEmail());
        logs.add("User logged in successfully");
        return logs;
    }
}