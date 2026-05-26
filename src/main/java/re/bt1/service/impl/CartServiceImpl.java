package re.bt1.service.impl;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import re.bt1.dto.CartItemRequest;
import re.bt1.entity.CartItem;
import re.bt1.repository.CartRepository;
import re.bt1.service.CartService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    @Override
    public CartItem addToCart(CartItemRequest request) {

        log.info(
                "Request thêm sản phẩm vào giỏ hàng: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        Optional<CartItem> optionalCartItem =
                cartRepository.findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId()
                );

        if (optionalCartItem.isPresent()) {

            CartItem existingItem = optionalCartItem.get();

            existingItem.setQuantity(
                    existingItem.getQuantity() + request.getQuantity()
            );

            log.info(
                    "Cộng dồn sản phẩm: productId={}, quantity mới={}",
                    existingItem.getProductId(),
                    existingItem.getQuantity()
            );

            return existingItem;
        }

        CartItem newItem = CartItem.builder()
                .userId(request.getUserId())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .build();

        cartRepository.save(newItem);

        log.info(
                "Thêm sản phẩm mới vào giỏ thành công: {}",
                newItem
        );

        return newItem;
    }

    @Override
    public List<CartItem> getCartByUserId(String userId) {

        log.info("Lấy giỏ hàng của userId={}", userId);

        return cartRepository.findByUserId(userId);
    }
}
