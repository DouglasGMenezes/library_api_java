package com.douglasgm.libraryapi.api;

import com.douglasgm.libraryapi.api.dto.AutorDTO;
import com.douglasgm.libraryapi.model.Autor;
import com.douglasgm.libraryapi.service.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.ServerProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Optional;
import java.util.UUID;


@RestController
@RequestMapping("/autores")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Void> salvar(@RequestBody AutorDTO autor){
        var autorEntity = autor.mapeiaAutor();
        autorService.salvarAutor(autorEntity);

        // constroe a url com o id passado.
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(autorEntity.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    };

    @GetMapping("/{id}")
    public ResponseEntity<AutorDTO> obter(@PathVariable("id") String id ){
        var idAutor = UUID.fromString(id);
       Optional<Autor> autorOptional =  autorService.obterPorId(idAutor);
       if(autorOptional.isPresent()){
            Autor autor = autorOptional.get();
            AutorDTO dto = new AutorDTO(
                    autor.getId(),
                    autor.getNome(),
                    autor.getData_nascimento(),
                    autor.getNacionalidade());
            return ResponseEntity.ok(dto);
       }
        return ResponseEntity.notFound().build();
    }

}















