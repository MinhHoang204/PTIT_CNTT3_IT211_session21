package ra.demo.security;

import jakarta.persistence.*;
import org.apache.catalina.User;
import java.time.Instant;

@Entity
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String token;
    private Instant expiryDate;
    private boolean revoked;

    @ManyToOne
    private User user;
}