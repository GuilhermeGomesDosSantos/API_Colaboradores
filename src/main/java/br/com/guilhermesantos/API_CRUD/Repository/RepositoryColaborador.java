package br.com.guilhermesantos.API_CRUD.Repository;

import br.com.guilhermesantos.API_CRUD.Entity.Colaborador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryColaborador extends JpaRepository<Colaborador, Long> {
    boolean existsByemailCorporativo(String emailCorporativo);
}
