package com.nerzon.debugging_demo.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@Slf4j
@RestController
public class PriceController {
    private final Map<String, Integer> promos = Map.of("SALE10", 10, "SALE20", 20);

    @GetMapping("/price")
    public int price(@RequestParam int price, @RequestParam String promo) {
        Integer percent = promos.get(promo);
        if (percent == null) {
            throw new ResponseStatusException(HttpStatusCode.valueOf(400), "Неизвестный промокод");
        }
        int discount = Math.toIntExact(Math.round(price * (percent / 100.)));
        log.debug("price={}, promo={}, percent={}, discount={}", price, promo, percent, discount);
        return price - discount;
    }
}
