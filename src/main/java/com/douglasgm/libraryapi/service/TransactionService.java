package com.douglasgm.libraryapi.service;

import com.douglasgm.libraryapi.model.Autor;
import com.douglasgm.libraryapi.model.enums.GeneroLivro;
import com.douglasgm.libraryapi.model.Livro;
import com.douglasgm.libraryapi.model.enums.Nacionalidade;
import com.douglasgm.libraryapi.repository.AutorRepository;
import com.douglasgm.libraryapi.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
public class TransactionService {

    @Autowired
    private AutorRepository autorRepository;
    @Autowired
    private LivroRepository livroRepository;

    @Transactional
    public void transacaoAtualizaData(){
        var autor = autorRepository.findById(UUID.fromString("44d47e03-07db-47e0-b8cc-c92c8c5b966e"));

        autor.get().setData_nascimento(LocalDate.of(1998,10,12));
    }

    @Transactional
    public void trasacao(){

        Autor autor = new Autor();
        autor.setNome("Mario");
        autor.setData_nascimento(LocalDate.of(1965,9,9));
        autor.setNacionalidade(Nacionalidade.FR);

        autorRepository.saveAndFlush(autor);

        Livro livro = new Livro();
        livro.setTitulo("Livro do Mario");
        livro.setIsbn("2555-FD33");
        livro.setGenero(GeneroLivro.BIOGRAFIA);
        livro.setPreco(BigDecimal.valueOf(120,90));
        livro.setDataPublicacao(LocalDate.of(1981,9,20));
        livro.setAutor(autor);

        livroRepository.saveAndFlush(livro);

        if(autor.getNome().equals("Antonio Bandeiras")){
            throw new RuntimeException("rollback..");
        }
    }

}





