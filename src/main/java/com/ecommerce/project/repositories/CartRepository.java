package com.ecommerce.project.repositories;

import com.ecommerce.project.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Long> {


    @Query("SELECT c FROM Cart c JOIN FETCH c.CartItems ci JOIN FETCH ci.product p WHERE p.id = ?1 ")
    static List<Cart> findCartsByProductId(Long productId) {
    }

    @Query("SELECT c FROM Cart c Where c.user.email = ?1 ")
    Cart findCartByEmail(String email);

    @Query("SELECT c FROM Cart c Where c.user.email = ?1  AND c.id=?2")
    Cart findCartByEmailAndCarId(String emailId, Long cartId);

}
