package org.api.commercely.users.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.api.commercely.users.entities.User;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserDto {
    private String name;

    private Integer age;

    private String email;

    private String password;

   public User toUser() {
        return new User(null, this.name, this.age, this.email, this.password);
    }
}
