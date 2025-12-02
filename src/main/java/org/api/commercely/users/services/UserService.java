package org.api.commercely.users.services;

import org.api.commercely.users.entities.User;
import org.api.commercely.users.repositories.UsersRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    private final UsersRepository usersRepository;

    public UserService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public User registerUser(User user) {
        return usersRepository.save(user);
    }

    public User loginUser(String email, String password) {
        Optional<User> userOpt = usersRepository.findByEmail(email);
        if (userOpt.isPresent() && password.equals(userOpt.get().getPassword())) {
            return userOpt.get();
        }
        throw new RuntimeException("Invalid email or password");
    }

    public Optional<User> getUserById(UUID id) {
        return usersRepository.findById(id);
    }
}
