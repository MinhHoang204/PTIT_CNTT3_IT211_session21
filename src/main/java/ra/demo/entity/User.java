package ra.demo.entity;

import jakarta.persistence.*;
import org.springframework.context.annotation.Role;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private String email;
    private Boolean status;

    @Enumerated(EnumType.STRING)
    private Role role;
}