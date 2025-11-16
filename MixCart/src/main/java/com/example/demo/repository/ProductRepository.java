package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Product;
import java.util.List;
import com.example.demo.entity.Categorie;


@Repository
public interface ProductRepository extends  JpaRepository<Product, Integer>{
	List<Product> findByCategorie(Categorie categorie);
	List<Product> findByCategorie_categoryid(int categorieid);
}
