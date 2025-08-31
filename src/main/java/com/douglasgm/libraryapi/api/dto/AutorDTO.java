package com.douglasgm.libraryapi.api.dto;

import com.douglasgm.libraryapi.model.Autor;
import com.douglasgm.libraryapi.model.enums.Nacionalidade;
import java.time.LocalDate;
import java.util.UUID;


public record AutorDTO(UUID id,
                       String nome,
                       LocalDate data_nascimento,
                       Nacionalidade nacionalidade) {

    public Autor mapeiaAutor(){
        Autor autor = new Autor();
        autor.setNome(this.nome);
        autor.setData_nascimento(this.data_nascimento);
        autor.setNacionalidade(this.nacionalidade);
        return autor;
    }

}
