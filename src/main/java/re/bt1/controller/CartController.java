package re.bt1.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import re.bt1.dto.CartItemRequest;
import re.bt1.entity.CartItem;
import re.bt1.service.CartService;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public CartItem addToCart(
            @Valid @RequestBody CartItemRequest request
    ) {

        log.info("API POST /api/cart/add được gọi");

        return cartService.addToCart(request);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(
            @PathVariable String userId
    ) {

        log.info("API GET /api/cart/{} được gọi", userId);

        return cartService.getCartByUserId(userId);
    }
}