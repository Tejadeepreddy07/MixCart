package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Token;
import com.example.demo.entity.User;

import jakarta.transaction.Transactional;

@Repository
public interface TokenRepository extends JpaRepository<Token, Integer>{
	Token findByJwttoken(String jwttoken);
	 Optional<Token> findAllByJwttoken(String jwttoken);
//	Optional<User> findAllByJwttooken(String jwttoken);
	void deleteAllByUser(User user);
	 @Transactional
	void deleteByjwttoken(String token);
}
