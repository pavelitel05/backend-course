package com.nerzon.library.dto;

import com.nerzon.library.entity.book.Checkout;

import java.time.Instant;
import java.time.LocalDate;

public record CheckoutResponse(
        Long id,
        Long bookId,
        String bookTitle,
        Long userId,
        Instant checkedOutAt,
        LocalDate dueDate,
        Instant returnedAt,
        boolean overdue
) {
    public static CheckoutResponse from(Checkout c) {
        return new CheckoutResponse(
                c.getId(),
                c.getBook().getId(),
                c.getBook().getTitle(),
                c.getUser().getId(),
                c.getCheckedOutAt(),
                c.getDueDate(),
                c.getReturnedAt(),
                c.isOverdue()
        );
    }
}