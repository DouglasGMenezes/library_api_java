package com.douglasgm.libraryapi.repository;

import com.douglasgm.libraryapi.model.Autor;
import com.douglasgm.libraryapi.model.enums.GeneroLivro;
import com.douglasgm.libraryapi.model.Livro;
import com.douglasgm.libraryapi.model.enums.Nacionalidade;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


@SpringBootTest
class LivroRepositoryTest {

    @Autowired
    LivroRepository livroRepository;
    @Autowired
    AutorRepository autorRepository;

    @Test
    void salvarTest(){
        Livro livro = new Livro();
        livro.setTitulo("As Aventeuras Do Meu Amigo ET");
        livro.setIsbn("2345-FD45");
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setPreco(BigDecimal.valueOf(54,90));
        livro.setDataPublicacao(LocalDate.of(2019,9,27));

        Autor autor = autorRepository.findById(UUID.fromString("034e1bea-c570-48eb-9632-6fe4bd580149")).orElse(null);
        livro.setAutor(autor);

        livroRepository.save(livro);
    }

    @Test
    void salvarCascadeTest(){

        Livro livro = new Livro();
        livro.setTitulo("Verificado");
        livro.setIsbn("3456-0987");
        livro.setGenero(GeneroLivro.MISTERIO);
        livro.setDataPublicacao(LocalDate.of(2013,3,23));
        livro.setPreco(BigDecimal.valueOf(90));

        Autor autor = new Autor();
        autor.setNome("Andre Nunes");
        autor.setNacionalidade(Nacionalidade.BR);
        autor.setData_nascimento(LocalDate.of(1989,2,28));

        livro.setAutor(autor);

        livroRepository.save(livro);

    }

    @Test
    void autualizaAutorLivroTest(){
        UUID idLivro = UUID.fromString("28ce340d-cd38-4697-93f4-11c87f15a065");
        var livroParaAtualizar = livroRepository.findById(idLivro).orElse(null);

        var autorId = autorRepository.findById(UUID.fromString("de6c3ec6-507b-4e60-9dff-8dc407337f73"))
                .orElse(null);

        livroParaAtualizar.setAutor(autorId);

        livroRepository.save(livroParaAtualizar);
    }

    @Test
    void deletarlivroTest(){
        UUID idLivro = UUID.fromString("9e2b1aeb-05b6-4217-96f5-94541aa29b63");
        livroRepository.deleteById(idLivro);
        System.out.println("Livro Deletado: " + idLivro);
    }

    @Test
    @Transactional
    void listarLivrosTest(){
        List<Livro> listar = livroRepository.findAll();
        listar.forEach(System.out::println);

    }

    @Test
    @Transactional
    void buscaLivroTest(){
        UUID id = UUID.fromString("28ce340d-cd38-4697-93f4-11c87f15a065");
        var livro = livroRepository.findById(id).orElse(null);
        System.out.println("Livro titulo: " + livro.getTitulo());
        System.out.println("Genero livro: " + livro.getGenero());
        System.out.println("Preco livro: " + livro.getPreco());
        System.out.println("Nome Autor: " + livro.getAutor().getNome());

    }

    @Test
    void buscaPorGeneroTest(){
        List<Livro> lista = livroRepository.findByGenero(GeneroLivro.MISTERIO, "dataPublicacao");
        lista.forEach(System.out::println);
    }

    @Test
    void buscaPorGeneroPositionalTest(){
        List<Livro> lista = livroRepository.findByGeneroPositional(GeneroLivro.MISTERIO, "dataPublicacao");
        lista.forEach(System.out::println);
    }

    @Test
    void buscaPorPrecoTest(){
        List<Livro> lista = livroRepository.findByPreco(BigDecimal.valueOf(0,0));
        lista.forEach(System.out::println);
    }

    @Test
    void buscaPorTituloTest(){
        Livro titulo = livroRepository.findByTitulo("Antes de Você");
        titulo.getTitulo();
    }

    @Test
    void buscaPorPrecoTituloTest(){
        var preco = BigDecimal.valueOf(90,0);
        var titulo = "Antes de Você";

        List<Livro> lista = livroRepository.findByPrecoAndTitulo(preco, titulo);
        lista.forEach(System.out::println);
    }
    
    @Test
    void buscaPrecoOuTituloTest(){
        var preco = BigDecimal.valueOf(0,0);
        var titulo = "Antes de Você";

        List<Livro> lista = livroRepository.findByPrecoOrTitulo(preco, titulo);
        lista.forEach(System.out::println);
    }

    @Test
    void listarTodosComQueryJDBCTest(){
        var resultado = livroRepository.listarTodos();
        resultado.forEach(System.out::println);
    }

    @Test
    void listarAutoreslivroQueryTest(){
        var resultado = livroRepository.listarAutoresLivros();
        resultado.forEach(System.out::println);
    }

    @Test
    void listarGeneroLivroAutoresBrTest(){
        var resultado = livroRepository.listarGeneroAutoresBr();
        resultado.forEach(System.out::println);
    }

    @Test
    void deletarPorGeneroTest(){
        livroRepository.deletarByGenero(GeneroLivro.ROMANCE);
        System.out.println("Deletado genero: " + GeneroLivro.ROMANCE );
    }

    @Test
    void atualizarDataPublicacaoTest(){
        livroRepository.updateDataAtualizacao(LocalDate.of(2000,01,01));
        System.out.println("Data de Publicacao atualizada para: " + LocalDate.of(2000,01,01));
    }
}












