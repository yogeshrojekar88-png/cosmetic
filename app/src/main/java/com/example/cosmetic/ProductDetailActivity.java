package com.example.cosmetic;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {

    ImageButton btnBack, btnShare, btnWishlist;
    Button btnAddToCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        // Initialize Views
        btnBack = findViewById(R.id.btn_back);
        btnShare = findViewById(R.id.btn_share);
        btnWishlist = findViewById(R.id.btn_wishlist);

        btnAddToCart = findViewById(R.id.btn_add_to_cart);

        // Back Button
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        // Share Button
        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Toast.makeText(ProductDetailActivity.this,
                        "Share Clicked",
                        Toast.LENGTH_SHORT).show();

            }
        });

        // Wishlist Button
        btnWishlist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Toast.makeText(ProductDetailActivity.this,
                        "Added to Wishlist",
                        Toast.LENGTH_SHORT).show();

            }
        });

        // Add To Cart Button
        btnAddToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Toast.makeText(ProductDetailActivity.this,
                        "Product Added to Cart",
                        Toast.LENGTH_SHORT).show();

            }
        });

    }
}