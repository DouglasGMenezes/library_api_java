package com.douglasgm.libraryapi;

import com.douglasgm.libraryapi.model.Autor;
import com.douglasgm.libraryapi.repository.AutorRepository;
import com.sun.jdi.PrimitiveValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.time.LocalDate;

@SpringBootApplication
@EnableJpaAuditing
public class LibraryapiApplication {


	public static void main(String[] args) {
		SpringApplication.run(LibraryapiApplication.class, args);

	}


}
