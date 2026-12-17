package com.nerzon.library.entity.book;

import com.nerzon.library.entity.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "checkouts")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Checkout {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Column(nullable = false)
    private Instant checkedOutAt;

    @Column(nullable = false)
    private LocalDate dueDate;

    private Instant returnedAt;

    @Transient
    public boolean isReturned() {
        return returnedAt != null;
    }

    @Transient
    public boolean isOverdue() {
        return returnedAt == null && LocalDate.now().isAfter(dueDate);
    }
}