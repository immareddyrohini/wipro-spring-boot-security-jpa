package com.gl.mongo.webflux;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController
public class ProductController {

	
	@Autowired
	ProductRepo productRepo;
	
	@PostMapping("/product/add")
	public Mono<Product> addProduct(@RequestParam String name,@RequestParam double price) {
		Product product = new Product(name, price);
		return productRepo.save(product);
		}
}
