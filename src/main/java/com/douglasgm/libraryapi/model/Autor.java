package com.douglasgm.libraryapi.model;

import com.douglasgm.libraryapi.model.enums.Nacionalidade;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "autor", schema = "public")
@Data
@ToString(exclude = "livros")
@EntityListeners(AuditingEntityListener.class)
public class Autor {

    @Id
    @Column(name = "id")
    @GeneratedValue( strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "nome",length = 100, nullable = false)
    private String nome;
    @Column(name = "data_nascimento", nullable = false)
    private LocalDate data_nascimento;
    @Enumerated(EnumType.STRING)
    @Column(name = "nacionalidade", nullable = false, length = 50)
    private Nacionalidade nacionalidade;

    //  @Transient
    @OneToMany(mappedBy = "autor")
    private List<Livro> livros;

//  Auditoria:
    @CreatedDate
    @Column(name = "data_cadastro")
    private LocalDateTime dataCadastro;
    @LastModifiedDate
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    @Column(name = "id_usuario")
    private UUID idUsuario;

    public Autor(){};


}







