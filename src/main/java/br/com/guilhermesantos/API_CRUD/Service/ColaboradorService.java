package br.com.guilhermesantos.API_CRUD.Service;

import br.com.guilhermesantos.API_CRUD.Entity.Colaborador;
import br.com.guilhermesantos.API_CRUD.Repository.RepositoryColaborador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ColaboradorService {
    @Autowired
    private RepositoryColaborador repositoryColaborador;

    public Colaborador cadastrar(Colaborador colaborador){
        return  repositoryColaborador.save(colaborador);
    }
}
