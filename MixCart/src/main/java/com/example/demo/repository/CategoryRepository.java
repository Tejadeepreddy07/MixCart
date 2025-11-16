package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Categorie;


@Repository
public interface CategoryRepository extends JpaRepository<Categorie, Integer> {

		Categorie findBycategoryname(String categoryname);
}
