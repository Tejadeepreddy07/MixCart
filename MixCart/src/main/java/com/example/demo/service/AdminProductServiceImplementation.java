package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductRespone;
import com.example.demo.entity.Categorie;
import com.example.demo.entity.Product;
import com.example.demo.entity.ProductImage;
import com.example.demo.entity.User;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductImageRepository;
import com.example.demo.repository.ProductRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

@Service
public class AdminProductServiceImplementation implements AdminProductService {

	ProductRepository productRepository;
	ProductImageRepository productImageRepository;
	CategoryRepository categoryRepository;
	
	
	@Autowired
	public AdminProductServiceImplementation(ProductRepository productRepository,
			ProductImageRepository productImageRepository, CategoryRepository categoryRepository) {
		super();
		this.productRepository = productRepository;
		this.productImageRepository = productImageRepository;
		this.categoryRepository = categoryRepository;
	}



	@Override
	 @Transactional
	public ProductRespone addproduct(ProductRequest productRequest, HttpServletRequest request) {
		
		User user=(User)request.getAttribute("authenticatedUser");
		if(user==null) {
			return new ProductRespone("Unauthorized User", null);
		}
		Categorie categorie=categoryRepository.findBycategoryname(productRequest.getCategoryname());
		if(categorie==null) {
			categorie = new Categorie();
			categorie.setCategoryname(productRequest.getCategoryname());
			categoryRepository.save(categorie);
		}
		
		
		Product product=new Product(productRequest.getName(), 
								    productRequest.getDescription(), 
								    productRequest.getPrice(), 
								    productRequest.getStock(), 
								    categorie, LocalDateTime.now(), LocalDateTime.now());
		
		productRepository.save(product);
		
		ProductImage productimage=new ProductImage(product,productRequest.getImageurl());
		productImageRepository.save(productimage);
		// TODO Auto-generated method stub
		return  new ProductRespone("successfully product is inserted", productRequest);
	}



	@Override
//	 @Transactional
	public ProductRespone updateproduct(ProductRequest productRequest, int productId, HttpServletRequest request) {
		User user=(User)request.getAttribute("authenticatedUser");
		if(user==null) {
			return new ProductRespone("Unauthorized User", null);
		}
		
		Product product =productRepository.findById(productId).orElse(null);
		if(product==null) {
			return new ProductRespone("no product", null);
		}
		
		Categorie categorie=categoryRepository.findBycategoryname(productRequest.getCategoryname());
		if(categorie==null) {
			categorie = new Categorie();
			categorie.setCategoryname(productRequest.getCategoryname());
			categoryRepository.save(categorie);
		}
		product.setName(productRequest.getName());
		product.setDescription(productRequest.getDescription());
		product.setPrice(productRequest.getPrice());
		product.setStock(productRequest.getStock());
		product.setUpdatedAt(LocalDateTime.now());
		product.setCategorie(categorie);
		
//		List<ProductImage> image=productImageRepository.findByproduct(product);
//		image.get(0).setImageurl(productRequest.getImageurl());
		productRepository.save(product);
		 List<ProductImage> images = productImageRepository.findByproduct(product);
	        if (!images.isEmpty()) {
	            ProductImage img = images.get(0);
	            img.setImageurl(productRequest.getImageurl());
	            productImageRepository.save(img);  // IMPORTANT FIX
	        }
		return  new ProductRespone("successfully product is updated", productRequest);
	}



	@Override
	 @Transactional
	public ProductRespone deleteproduct(int productId, HttpServletRequest request) {
		User user=(User)request.getAttribute("authenticatedUser");
		if(user==null) {
			return new ProductRespone("Unauthorized User", null);
		}
		Product product =productRepository.findById(productId).orElse(null);
		if(product==null) {
			return new ProductRespone("no product", null);
		}
		
		productRepository.delete(product);
		return  new ProductRespone("successfully product is deleted", product);
	}

	// to print/get product
	@Override
	 @Transactional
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
	public ProductRespone getProductsbyid(int id, HttpServletRequest request) {
		// TODO Auto-generated method stub
		Product p =productRepository.findById(id).orElse(null);
//		List<Map<String, Object>> productList = new ArrayList<>();
		Map<String, Object> productData = new HashMap<>();
        productData.put("product_id", p.getProductid());
        productData.put("name", p.getName());
        productData.put("categoryname", p.getCategorie().getCategoryname());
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

//        productList.add(productData);
        return new ProductRespone("List ofa Products", productData);
	}



}
