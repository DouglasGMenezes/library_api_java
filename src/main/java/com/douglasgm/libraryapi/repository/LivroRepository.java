package com.douglasgm.libraryapi.repository;

import com.douglasgm.libraryapi.model.Autor;
import com.douglasgm.libraryapi.model.enums.GeneroLivro;
import com.douglasgm.libraryapi.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * @see LivroRepositoryTest
 */

public interface LivroRepository extends JpaRepository<Livro, UUID> {

    List<Livro> findByAutor(Autor autor);
    Livro findByTitulo(String titulo);
    List<Livro> findByPreco(BigDecimal preco);
    List<Livro> findByDataPublicacao(LocalDate dataPublicacao);

    Livro findByIsbn(String isbn);

    List<Livro> findByPrecoAndTitulo(BigDecimal preco, String titulo);

    List<Livro> findByPrecoOrTitulo(BigDecimal preco, String titulo);

    @Query(" select l from Livro as l order by l.titulo, l.preco ")
    List<Livro> listarTodos();

    @Query(" select a from Livro l join l.autor a")
    List<String> listarAutoresLivros();

    @Query("""
            select l.genero
            from Livro l
            join l.autor a
            where a.nacionalidade = 'BR'
            order by l.genero
            """)
    List<String> listarGeneroAutoresBr();

    @Query("select l from Livro l where l.genero = :genero order by :paramOrdenacao")
    List<Livro> findByGenero(@Param("genero") GeneroLivro generoLivro, @Param("paramOrdenacao") String nomePropriedade);

    @Query("select l from Livro l where l.genero = ?1 order by ?2")
    List<Livro> findByGeneroPositional( GeneroLivro generoLivro, String nomePropriedade);

    @Modifying
    @Transactional
    @Query( " delete from Livro where genero = ?1 " )
    void deletarByGenero(GeneroLivro genero);

    @Transactional
    @Modifying
    @Query(" update Livro set dataPublicacao = ?1 ")
    void updateDataAtualizacao(LocalDate novaData);
 }












