package org.api.commercely.users.services;

import org.api.commercely.users.entities.User;
import org.api.commercely.users.repositories.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsersService {
    private UsersRepository usersRepository;

    public UsersService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public User registerUser(User user) {
        return usersRepository.save(user);
    }

    public User loginUser(String email, String password) {
        return usersRepository.getUserByEmailAndPassword(email, password);
    }
}
