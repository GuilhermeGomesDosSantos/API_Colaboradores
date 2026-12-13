package br.com.guilhermesantos.API_CRUD.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.xml.crypto.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "colaborador")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Colaborador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @NotBlank(message = "The nomeCompleto field is can't be null")
    String nomeCompleto;
    @NotBlank(message = "The cpf field is can't be null")
    String cpf;
    String emailCorporativo;
    @NotBlank(message = "The cargo field is can't be null")
    String cargo;
    @NotBlank(message = "The departamento field is can't be null")
    String departamento;
    @NotBlank(message = "The gestorResponsavel field is can't be null")
    String gestorResponsavel;
    @NotBlank(message = "The tipoContrato field is can't be null")
    String tipoContrato;
    @NotBlank(message = "The modalidadeTrabalho field is can't be null")
    String modalidadeTrabalho;
    @NotNull(message = "The dataAdmissao field is can't be null")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate dataAdmissao;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate dataDesligamento;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate dataInicioFerias;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate dataRetornoFerias;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate dataInicioAfastamento;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate dataRetornoAfastamento;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDateTime dataRegistro;
    LocalDateTime dataModificacao;
    @NotBlank(message = "The status field is can't be null")
    String status;

    @PrePersist
    public void prePersist(){
        this.setDataRegistro(LocalDateTime.now());
    }
}
