package com.douglasgm.libraryapi.repository;

import com.douglasgm.libraryapi.model.Autor;
import com.douglasgm.libraryapi.model.enums.GeneroLivro;
import com.douglasgm.libraryapi.model.Livro;
import com.douglasgm.libraryapi.model.enums.Nacionalidade;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;



@SpringBootTest
public class AutorRepositoryTest {

    @Autowired
    private AutorRepository autorRepository;
    @Autowired
    LivroRepository livroRepository;

    @Test
    public void salvarTest(){
        var autor = new Autor();
        autor.setNome("Fernanda");
        autor.setData_nascimento(LocalDate.of(1989, 02, 22));
        autor.setNacionalidade(Nacionalidade.FR);

        var autor01 = autorRepository.save(autor);

        System.out.println("Autor carlo criado com sucesso.");
        System.out.println("sout + tab - ATALHO");

    }

    @Test
    public void exSalvarAutor() {
        Autor autor = new Autor();
        autor.setNome("Lucas");
        autor.setNacionalidade(Nacionalidade.BR);
        autor.setData_nascimento(LocalDate.of(1950, 7, 20));

        var autorSalvo = autorRepository.save(autor);
        System.out.println("Autor salvo!" + autorSalvo);
    }

    @Test
    public void atualizaTest(){
        Optional<Autor> autodb = autorRepository.findById(UUID.fromString("bf6ade6e-8447-4b92-bf41-4f89c9de2742"));

        if(autodb.isPresent()){
            Autor autorBuscado = autodb.get();
            System.out.println("Dados do autor:");

            autorBuscado.setNacionalidade(Nacionalidade.FR);
            autorRepository.save(autorBuscado);
        }
    }

    @Test // update - versao melhorada do teste
    public void atualizaTest02(){
        Optional<Autor> autodb = autorRepository.findById(UUID.fromString("bf6ade6e-8447-4b92-bf41-4f89c9de2742"));

        assertTrue(autodb.isPresent(), "Autor não encontrado no banco");

        Autor autorBuscado = autodb.get();
        autorBuscado.setNome("Luisa");
        autorRepository.save(autorBuscado);

        Autor autorAtualizado = autorRepository.findById(autorBuscado.getId()).orElseThrow();
        assertEquals("Luisa", autorAtualizado.getNome());
    }

    @Test
    public void listarTest(){
        List<Autor> listar = autorRepository.findAll();
        listar.forEach(System.out::println);
    }

    @Test
    public void countTest(){
        System.out.println("Contagem de autores: " + autorRepository.count() );
    }

    @Test
    public void deletarPorIdTest(){
        var autorId = UUID.fromString("c0ca2156-8769-42af-a0d7-7cd930e2abe3");
        autorRepository.deleteById(autorId);
    }

    @Test // Delatar por objeto
    public void deletarTest(){
        var autorId = UUID.fromString("6d2c7424-4f88-4a28-9523-647eaee2d03d");
        var autor = autorRepository.findById(autorId).get();
        autorRepository.delete(autor);
    }

    @Test
    void salvarLivroAutorTest(){
        Autor autor = new Autor();
        autor.setNome("Antonio Bandeiras");
        autor.setData_nascimento(LocalDate.of(1965,9,9));
        autor.setNacionalidade(Nacionalidade.JP);

        Livro livro = new Livro();
        livro.setTitulo("O Pico Da Montanha Dourada");
        livro.setIsbn("2555-FD33");
        livro.setGenero(GeneroLivro.BIOGRAFIA);
        livro.setPreco(BigDecimal.valueOf(120,90));
        livro.setDataPublicacao(LocalDate.of(1981,9,20));
        livro.setAutor(autor);

        Livro livro2 = new Livro();
        livro2.setTitulo("Lambida Salgada");
        livro2.setIsbn("2555-F0003");
        livro2.setGenero(GeneroLivro.FANTASIA);
        livro2.setPreco(BigDecimal.valueOf(200,90));
        livro2.setDataPublicacao(LocalDate.of(1990,9,20));
        livro2.setAutor(autor);

// Usando Builder para setar o objeto:
//        Livro livro3 = Livro.builder()
//                .titulo("Novo na Fila")
//                .isbn("jaja-9090")
//                .preco(BigDecimal.valueOf(90,0))
//                .dataPublicacao(LocalDate.of(1999,8,23))
//                .genero(GeneroLivro.ROMANCE)
//                .build();

// Outra forma, precisa ter contrutor na classe
//        Livro livro2 = new Livro(
//                "Lambida Salgada",
//                "2555-F0003",
//                GeneroLivro.FANTASIA,
//                BigDecimal.valueOf(200.90),
//                LocalDate.of(1990, 9, 20),
//                autor
//        );


        List<Livro> novaLista = new ArrayList<>();
        autor.setLivros(novaLista);
        autor.getLivros().add(livro);
        autor.getLivros().add(livro2);

        autorRepository.save(autor);
        livroRepository.saveAll(autor.getLivros());
    }

//    @Transactional
    @Test
    void listarLivrosAutorTest(){
        UUID id = UUID.fromString("de6c3ec6-507b-4e60-9dff-8dc407337f73");
        var autor = autorRepository.findById(id).get();

        List<Livro> listaLivros = livroRepository.findByAutor(autor);
        autor.setLivros(listaLivros);

        autor.getLivros().forEach(System.out::println);
    }

}
















