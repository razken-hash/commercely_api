package org.api.commercely.users.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue
    private UUID id; // Use UUID instead of Long

    private String name;

    private Integer age;

    private String email;

    private String password;
}
