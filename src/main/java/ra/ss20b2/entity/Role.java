package ra.ss20b2.entity;

import jakarta.persistence.*;

@Entity
public class Role {
    @Id @GeneratedValue
    private Long id;
    private String roleName; // ROLE_ADMIN, ROLE_ARTIST
}
