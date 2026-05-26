package re.bt1.service;


import re.bt1.dto.CartItemRequest;
import re.bt1.entity.CartItem;

import java.util.List;

public interface CartService {

    CartItem addToCart(CartItemRequest request);

    List<CartItem> getCartByUserId(String userId);
}
