package com.nerzon.library.repository;

import com.nerzon.library.entity.book.Checkout;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CheckoutRepository extends JpaRepository<Checkout, Long> {
    boolean existsByBookIdAndReturnedAtIsNull(Long bookId);

    @EntityGraph(attributePaths = {"book", "user"})
    List<Checkout> findAllByUserEmailOrderByCheckedOutAtDesc(String email);

    @EntityGraph(attributePaths = {"book", "user"})
    List<Checkout> findAllByOrderByCheckedOutAtDesc();
}
