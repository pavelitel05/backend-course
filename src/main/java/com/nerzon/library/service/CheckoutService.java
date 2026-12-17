package com.nerzon.library.service;

import com.nerzon.library.dto.CheckoutResponse;
import com.nerzon.library.entity.book.Book;
import com.nerzon.library.entity.book.Checkout;
import com.nerzon.library.entity.user.User;
import com.nerzon.library.repository.BookRepository;
import com.nerzon.library.repository.CheckoutRepository;
import com.nerzon.library.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CheckoutService {

    private static final int LOAN_DAYS = 14;

    private final CheckoutRepository checkoutRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    @Transactional
    public CheckoutResponse checkout(String email, Long bookId) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));

        if (checkoutRepository.existsByBookIdAndReturnedAtIsNull(bookId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Book is already checked out");
        }

        Checkout checkout = Checkout.builder()
                .user(user)
                .book(book)
                .checkedOutAt(Instant.now())
                .dueDate(LocalDate.now().plusDays(LOAN_DAYS))
                .build();

        return CheckoutResponse.from(checkoutRepository.save(checkout));
    }

    @Transactional
    public CheckoutResponse returnBook(String email, Long checkoutId) {
        Checkout checkout = checkoutRepository.findById(checkoutId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Checkout not found"));

        if (!checkout.getUser().getEmail().equals(email)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your checkout");
        }
        if (checkout.isReturned()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Book already returned");
        }

        checkout.setReturnedAt(Instant.now()); // dirty checking сам сделает UPDATE
        return CheckoutResponse.from(checkout);
    }

    @Transactional(readOnly = true)
    public List<CheckoutResponse> findMine(String email) {
        return checkoutRepository.findAllByUserEmailOrderByCheckedOutAtDesc(email).stream()
                .map(CheckoutResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<CheckoutResponse> findAll() {
        return checkoutRepository.findAllByOrderByCheckedOutAtDesc().stream()
                .map(CheckoutResponse::from)
                .toList();
    }
}