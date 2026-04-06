package dev.jonashc.bookshelf.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "notes")
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Long book;

    @Column(nullable = false, length = 2000)
    private String content;

    @Column(name = "page_reference")
    private Integer pageReference;

    @Enumerated(EnumType.STRING)
    private NoteType type = NoteType.COMMENT;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
