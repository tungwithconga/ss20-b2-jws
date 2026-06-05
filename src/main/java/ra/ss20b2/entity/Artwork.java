package ra.ss20b2.entity;

import jakarta.persistence.*;

@Entity
public class Artwork {
    @Id @GeneratedValue
    private Long id;
    private String title;
    private String description;
    private boolean isPublished;

    @ManyToOne
    private Account owner;
}
