package com.literalura.biblo;

import com.literalura.biblo.repository.AutorRepository;
import com.literalura.biblo.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.literalura.biblo.principal.Principal;

import java.io.IOException;
import java.util.Scanner;

@SpringBootApplication
public class BibloApplication implements CommandLineRunner {

	@Autowired
	private LibroRepository libroRepository;


	@Autowired
	private AutorRepository autorRepository;

	public static void main(String[] args) throws IOException, InterruptedException {
		SpringApplication.run(BibloApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println(autorRepository);

		Principal principal = new Principal(libroRepository, autorRepository);
		principal.muestraElMenu();
	}
}
