package com.douglasgm.libraryapi.repository;

import com.douglasgm.libraryapi.model.Autor;
import com.douglasgm.libraryapi.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

/**
 * @see AutorRepositoryTest
 */

@Repository
public interface AutorRepository extends JpaRepository<Autor,UUID> {

}
