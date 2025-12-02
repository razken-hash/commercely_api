package org.api.commercely.users.repositories;

import org.api.commercely.users.entities.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UsersRepository extends CrudRepository<User, Long> {
    User getUserByEmailAndPassword(String email, String password);
}
