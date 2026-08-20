package com.example.demo.controller;

import com.example.demo.entity.Wishlist;
import com.example.demo.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@CrossOrigin(origins = "*")
public class WishlistController {

    private final WishlistService wishlistService;

    WishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }

    // ==========================
    // ADD TO WISHLIST
    // ==========================
    @PostMapping
    public Wishlist addWishlist(@RequestBody Wishlist wishlist) {
        return wishlistService.addToWishlist(wishlist);
    }

    // ==========================
    // GET ALL WISHLIST ITEMS
    // ==========================
    @GetMapping
    public List<Wishlist> getWishlist() {
        return wishlistService.getAllWishlistItems();
    }

    // ==========================
    // GET WISHLIST ITEM BY ID
    // ==========================
    @GetMapping("/{id}")
    public Wishlist getWishlistItem(@PathVariable Long id) {
        return wishlistService.getWishlistById(id);
    }

    // ==========================
    // GET WISHLIST BY USER ID
    // ==========================
    @GetMapping("/user/{userId}")
    public List<Wishlist> getWishlistByUserId(@PathVariable Long userId) {
        return wishlistService.getWishlistByUserId(userId);
    }

    // ==========================
    // UPDATE WISHLIST ITEM
    // ==========================
    @PutMapping("/{id}")
    public Wishlist updateWishlist(@PathVariable Long id,
                                   @RequestBody Wishlist wishlist) {
        return ((WishlistController) wishlistService).updateWishlist(id, wishlist);
    }

    // ==========================
    // DELETE WISHLIST ITEM
    // ==========================
    @DeleteMapping("/{id}")
    public void deleteWishlist(@PathVariable Long id) {
        wishlistService.deleteWishlist(id);
    }
}