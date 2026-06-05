package ra.ss20b2.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
public class Account {
    @Id @GeneratedValue
    private Long id;
    private String username;
    private String password;
    private boolean isActive;

    @ManyToMany(fetch = FetchType.EAGER)
    private Set<Role> roles;

    // getters & setters
}
