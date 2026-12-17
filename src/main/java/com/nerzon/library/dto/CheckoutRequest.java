package com.nerzon.library.dto;

import jakarta.validation.constraints.NotNull;

public record CheckoutRequest(@NotNull Long bookId) {}