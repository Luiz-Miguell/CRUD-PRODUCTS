package com.miguel.crud.produtos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
public class CrudProdutosApplication {

	@GetMapping
	public static void main(String[] args) {
		SpringApplication.run(CrudProdutosApplication.class, args);
	}

}
