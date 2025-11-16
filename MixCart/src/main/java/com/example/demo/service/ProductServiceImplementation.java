package com.example.demo.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ProductRespone;
import com.example.demo.entity.Categorie;
import com.example.demo.entity.Product;
import com.example.demo.entity.ProductImage;
import com.example.demo.entity.User;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductImageRepository;
import com.example.demo.repository.ProductRepository;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class ProductServiceImplementation implements ProductService {
	
	
	ProductRepository productRepository;
	ProductImageRepository productImageRepository;
	CategoryRepository categoryRepository;
	
	
	@Autowired
	public ProductServiceImplementation(ProductRepository productRepository,
			ProductImageRepository productImageRepository, CategoryRepository categoryRepository) {
		super();
		this.productRepository = productRepository;
		this.productImageRepository = productImageRepository;
		this.categoryRepository = categoryRepository;
	}



	@Override
	public ProductRespone getProducts(String categoryname,HttpServletRequest request) {
		// TODO Auto-generated method stub
		User user=(User)request.getAttribute("authenticatedUser");
		if(user==null) {
			return new ProductRespone("Unauthorized User", null);
		}
		List<Product> products=getProductBycategory(categoryname);
		if(products.isEmpty()) {
			return new ProductRespone("noproduct of category:"+categoryname, null);
		}
		
		 Map<String, Object> response = new HashMap<>();

	        // Add user details
	        Map<String, Object> userData = new HashMap<>();
	        userData.put("role", user.getRole().getRolename());
	        userData.put("email", user.getUseremail());
	        response.put("user", userData);

	        // Add products list
	        List<Map<String, Object>> productList = new ArrayList<>();
	        for (Product p : products) {
	            Map<String, Object> productData = new HashMap<>();
	            productData.put("product_id", p.getProductid());
	            productData.put("name", p.getName());
	            productData.put("description", p.getDescription());
	            productData.put("price", p.getPrice());
	            productData.put("stock", p.getStock());

	            // Get image URLs
	            List<ProductImage> prodImages = productImageRepository.findByProduct_productid(p.getProductid());
	            List<String> imageUrls = new ArrayList<>();
	            for (ProductImage img : prodImages) {
	                imageUrls.add(img.getImageurl());
	            }
	            productData.put("images", imageUrls);

	            productList.add(productData);
	        }
	        response.put("products", productList);
		
		return new ProductRespone("List ofa Products", response);
	}



	@Override
	public List<Product> getProductBycategory(String categoryname) {
		if(categoryname!=null && !categoryname.isEmpty()) {
			Categorie categorie=categoryRepository.findBycategoryname(categoryname);
			if(categorie!=null) {
				return productRepository.findByCategorie_categoryid(categorie.getCategoryid());
			} else {
				return (new ArrayList<>());
			}
		}
		return productRepository.findAll();
	}

	@Override
	public List<String> getimageOfProduct(int productid) {
		
		List<ProductImage> prodimage=productImageRepository.findByProduct_productid(productid);
		List<String> img=new ArrayList<>();
		for(ProductImage p:prodimage) {
			img.add(p.getImageurl());
		}
		return img;
	}

}
