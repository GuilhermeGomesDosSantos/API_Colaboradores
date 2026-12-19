package br.com.guilhermesantos.API_CRUD.Controller;

import br.com.guilhermesantos.API_CRUD.DTO.DtoColaborador;
import br.com.guilhermesantos.API_CRUD.Entity.Colaborador;
import br.com.guilhermesantos.API_CRUD.Service.ColaboradorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("api/")
public class ControllerColaborador {
    @Autowired
    ColaboradorService colaboradorService;

    @GetMapping("/testConnection")
    private ResponseEntity<String> testConnection(){
        return ResponseEntity.ok("Hello World!");
    }

    @PostMapping("/cadastrar/colaborador")
    private ResponseEntity<DtoColaborador> cadastrar(@RequestBody @Valid Colaborador colaborador, UriComponentsBuilder uriComponentsBuilder){
        Colaborador novoColaborador = colaboradorService.cadastrar(colaborador);

        var URI = uriComponentsBuilder.path("api/cadastrar/colaborador/{id}").buildAndExpand(novoColaborador.getId()).toUri();
        return ResponseEntity.created(URI).body(new DtoColaborador(colaborador));
//        return ResponseEntity.status(HttpStatus.OK).body("Hello World!");
    }

    @GetMapping("colaborador/{id}")
    private ResponseEntity<DtoColaborador> retornaColaborador(@PathVariable Long id){
        Colaborador colaborador = colaboradorService.buscarColaboradorId(id);
        return ResponseEntity.ok().body(new DtoColaborador(colaborador));
    }

    @GetMapping("colaborador")
    private ResponseEntity<Page<Colaborador>> retornaTodosColaboradores(@PageableDefault() Pageable pageable){

        Page<Colaborador> lista = colaboradorService.buscarTodosColaboradores(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(lista);
    }
}
