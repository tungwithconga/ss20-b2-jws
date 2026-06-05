package ra.ss20b2.entity;

import jakarta.persistence.*;

@Entity
public class TokenSession {
    @Id @GeneratedValue
    private Long id;
    private String refreshTokenValue;
    private boolean isRevoked;
    private boolean isExpired;

    @ManyToOne
    private Account account;
}
