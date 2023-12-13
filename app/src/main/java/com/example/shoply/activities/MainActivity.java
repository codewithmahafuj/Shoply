package com.example.shoply.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;

import android.os.Bundle;
import android.widget.GridLayout;

import com.example.shoply.R;
import com.example.shoply.adapters.CategoryAdapter;
import com.example.shoply.adapters.ProductAdapter;
import com.example.shoply.databinding.ActivityMainBinding;
import com.example.shoply.model.Category;
import com.example.shoply.model.Product;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {


    ActivityMainBinding binding;
    CategoryAdapter categoryAdapter;
    ArrayList<Category> categories;


    ProductAdapter productAdapter;
    ArrayList<Product> products;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        initCategories();
        initProducts();
    }

    void initCategories(){
        categories = new ArrayList<>();

        categories.add(new Category("Sports & outdoor", "https://i.ibb.co/2MzNGJ5/dribbble.png", "#eb3b5a", "description", 1));
        categories.add(new Category("Sports & outdoor", "https://i.ibb.co/2MzNGJ5/dribbble.png", "#fa8231", "description", 1));
        categories.add(new Category("Sports & outdoor", "https://i.ibb.co/2MzNGJ5/dribbble.png", "#20bf6b", "description", 1));
        categories.add(new Category("Sports & outdoor", "https://i.ibb.co/2MzNGJ5/dribbble.png", "#0fb9b1", "description", 1));
        categories.add(new Category("Sports & outdoor", "https://i.ibb.co/2MzNGJ5/dribbble.png", "#8854d0", "description", 1));
        categoryAdapter = new CategoryAdapter(this, categories);

        GridLayoutManager layoutManager = new GridLayoutManager(this, 4);
        binding.categoriesList.setLayoutManager(layoutManager);
        binding.categoriesList.setAdapter(categoryAdapter);
    }

    void initProducts(){
        products = new ArrayList<>();
        //product link
        //https://www.info-assas-in.top/ProductDetail.aspx?iid=211360269&pr=37.88
        products.add(new Product("Lenovo HD 116 Wireless Headphones", "https://images.hindustantimes.com/tech/rf/image_size_960x540/HT/p2/2020/02/21/Pictures/_42fd2380-546d-11ea-a3cd-8211a7b3c8e4.jpg", "dsks", 3700, 12, 1, 1));
        products.add(new Product("Lenovo HD 116 Wireless Headphones", "https://images.hindustantimes.com/tech/rf/image_size_960x540/HT/p2/2020/02/21/Pictures/_42fd2380-546d-11ea-a3cd-8211a7b3c8e4.jpg", "dsks", 3700, 12, 1, 1));
        products.add(new Product("Lenovo HD 116 Wireless Headphones", "https://images.hindustantimes.com/tech/rf/image_size_960x540/HT/p2/2020/02/21/Pictures/_42fd2380-546d-11ea-a3cd-8211a7b3c8e4.jpg", "dsks", 3700, 12, 1, 1));
        products.add(new Product("Lenovo HD 116 Wireless Headphones", "https://images.hindustantimes.com/tech/rf/image_size_960x540/HT/p2/2020/02/21/Pictures/_42fd2380-546d-11ea-a3cd-8211a7b3c8e4.jpg", "dsks", 3700, 12, 1, 1));
        products.add(new Product("Lenovo HD 116 Wireless Headphones", "https://images.hindustantimes.com/tech/rf/image_size_960x540/HT/p2/2020/02/21/Pictures/_42fd2380-546d-11ea-a3cd-8211a7b3c8e4.jpg", "dsks", 3700, 12, 1, 1));
        products.add(new Product("Lenovo HD 116 Wireless Headphones", "https://images.hindustantimes.com/tech/rf/image_size_960x540/HT/p2/2020/02/21/Pictures/_42fd2380-546d-11ea-a3cd-8211a7b3c8e4.jpg", "dsks", 3700, 12, 1, 1));
        productAdapter = new ProductAdapter(this, products);

        GridLayoutManager layoutManager = new GridLayoutManager(this, 2);
        binding.productList.setLayoutManager(layoutManager);
        binding.productList.setAdapter(productAdapter);
    }

}//1h:01m