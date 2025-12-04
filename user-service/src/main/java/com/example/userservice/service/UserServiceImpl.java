package com.example.userservice.service;

import com.example.userservice.dto.*;
import com.example.userservice.model.*;
import com.example.userservice.repository.UserRepository;
import com.example.userservice.security.JWTUtil;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTUtil jwtUtil;

    @Override
    public User registerClient(RegisterClientRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists.");
        }

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists.");
        }

        User user = new User();

        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setDateOfBirth(request.getDateOfBirth());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(Role.CLIENT);
        user.setUserType(UserType.CLIENT);

        ClientData clientData = new ClientData();
        user.setClientData(clientData);

        user.setActive(true);

        User saved = userRepository.save(user);

        String subject = "Aktivacija naloga";
        String content = "Zdravo " + saved.getFirstName() + ",\n\n" +
                "Vaš nalog je uspešno registrovan. (Ovde kasnije ide link za aktivaciju.)";

        NotificationMessage message = new NotificationMessage(
                NotificationMessage.Type.ACTIVATION_EMAIL,
                saved.getEmail(),
                subject,
                content
        );

        rabbitTemplate.convertAndSend(
                com.example.userservice.config.RabbitConfig.NOTIFICATION_QUEUE,
                message
        );

        return saved;
    }

    @Override
    public User registerManager(RegisterManagerRequest request) {

        if (userRepository.existsByEmail(request.getEmail()))
            throw new RuntimeException("Email already exists.");

        if (userRepository.existsByUsername(request.getUsername()))
            throw new RuntimeException("Username already exists.");

        User user = new User();

        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setDateOfBirth(request.getDateOfBirth());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(Role.MANAGER);
        user.setUserType(UserType.MANAGER);

        ManagerData managerData = new ManagerData();
        managerData.setRestaurantName(request.getRestaurantName());
        managerData.setEmploymentDate(request.getEmploymentDate());

        user.setManagerData(managerData);

        user.setActive(true);

        User saved = userRepository.save(user);

        String subject = "Aktivacija menadžer naloga";
        String content = "Zdravo " + saved.getFirstName() + ",\n\n" +
                "Vaš menadžer nalog je uspešno registrovan.";

        NotificationMessage message = new NotificationMessage(
                NotificationMessage.Type.ACTIVATION_EMAIL,
                saved.getEmail(),
                subject,
                content
        );

        rabbitTemplate.convertAndSend(
                com.example.userservice.config.RabbitConfig.NOTIFICATION_QUEUE,
                message
        );

        return saved;
    }

    @Override
    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found."));

        if (!user.isActive())
            throw new RuntimeException("User is not activated.");

        if (user.isBanned())
            throw new RuntimeException("User is banned.");

        authenticationManager.authenticate(
                new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getPassword()
                )
        );

        return jwtUtil.generateToken(user.getEmail(), user.getRole().name());
    }

    @Override
    public User editProfile(Long userId, EditProfileRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUsername(request.getUsername());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setDateOfBirth(request.getDateOfBirth());

        return userRepository.save(user);
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public void activateUser(String email) {
        User user = findByEmail(email);
        user.setActive(true);
        userRepository.save(user);
    }

    @Override
    public void banUser(Long userId) {
        User user = findById(userId);
        user.setBanned(true);
        userRepository.save(user);
    }

    @Override
    public void unbanUser(Long userId) {
        User user = findById(userId);
        user.setBanned(false);
        userRepository.save(user);
    }

    @Override
    public void incrementReservationCount(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setReservationCount(user.getReservationCount() + 1);
        userRepository.save(user);
    }

    @Override
    public void decrementReservationCount(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getReservationCount() > 0) {
            user.setReservationCount(user.getReservationCount() - 1);
            userRepository.save(user);
        }
    }
}
