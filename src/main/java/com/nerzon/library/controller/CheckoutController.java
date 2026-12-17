package com.nerzon.library.controller;

import com.nerzon.library.dto.CheckoutRequest;
import com.nerzon.library.dto.CheckoutResponse;
import com.nerzon.library.service.CheckoutService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/checkouts")
@RequiredArgsConstructor
public class CheckoutController {

    private final CheckoutService checkoutService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CheckoutResponse checkout(@AuthenticationPrincipal UserDetails principal,
                                     @Valid @RequestBody CheckoutRequest request) {
        return checkoutService.checkout(principal.getUsername(), request.bookId());
    }

    @PostMapping("/{id}/return")
    public CheckoutResponse returnBook(@AuthenticationPrincipal UserDetails principal,
                                       @PathVariable Long id) {
        return checkoutService.returnBook(principal.getUsername(), id);
    }

    @GetMapping("/my")
    public List<CheckoutResponse> mine(@AuthenticationPrincipal UserDetails principal) {
        return checkoutService.findMine(principal.getUsername());
    }

    @GetMapping
    public List<CheckoutResponse> findAll() {
        return checkoutService.findAll();
    }
}