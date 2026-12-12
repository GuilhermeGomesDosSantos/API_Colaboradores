package br.com.guilhermesantos.API_CRUD.DTO;

import br.com.guilhermesantos.API_CRUD.Entity.Colaborador;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record DtoColaborador(
        Long id,
        String nomeCompleto,
        String cpf,
        String emailCorporativo,
        String cargo,
        String departamento,
        String gestorResponsavel,
        String tipoContrato,
        String modalidadeTrabalho,
        LocalDate dataAdmissao,
        LocalDate dataDesligamento,
        LocalDate dataInicioFerias,
        LocalDate dataRetornoFerias,
        LocalDate dataInicioAfastamento,
        LocalDate dataRetornoAfastamento,
        LocalDateTime dataRegistro,
        LocalDateTime dataModificacao,
        String status) {

    public DtoColaborador(Colaborador colaborador){
        this(colaborador.getId(), colaborador.getCpf(), colaborador.getDepartamento(), colaborador.getEmailCorporativo(), colaborador.getCargo(), colaborador.getDepartamento(), colaborador.getGestorResponsavel(), colaborador.getTipoContrato(), colaborador.getModalidadeTrabalho(), colaborador.getDataAdmissao(), colaborador.getDataDesligamento(), colaborador.getDataInicioFerias(), colaborador.getDataRetornoFerias(), colaborador.getDataInicioAfastamento(), colaborador.getDataRetornoAfastamento(), colaborador.getDataRegistro(), colaborador.getDataModificacao(), colaborador.getStatus());
    }
}
