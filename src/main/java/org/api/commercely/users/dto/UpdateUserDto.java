package org.api.commercely.users.dto;

import lombok.*;
import org.api.commercely.users.entities.User;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateUserDto {
    private String name;
    private Integer age;
    private String email;
    private String password;

    public User toUser(String hashedPassword) {
        return User.builder()
                .name(this.name)
                .age(this.age)
                .email(this.email)
                .password(hashedPassword)
                .build();
    }
}
