package br.com.guilhermesantos.API_CRUD.Service;

import br.com.guilhermesantos.API_CRUD.Entity.Colaborador;
import br.com.guilhermesantos.API_CRUD.Repository.RepositoryColaborador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ColaboradorService {
    boolean validacao = true;
    @Autowired
    private RepositoryColaborador repositoryColaborador;

    private boolean verificarEmail(String email){
        return repositoryColaborador.existsByemailCorporativo(email);
    }

    private Set<String> palavrasEspeciais = Set.of(
            "da",
            "de",
            "do",
            "das",
            "dos",
            "e",
            "silva",
            "junior",
            "júnior",
            "filho",
            "filha",
            "neto",
            "neta",
            "sobrinho",
            "sobrinha"
    );
    public Colaborador cadastrar(Colaborador colaborador){
        Colaborador novoColaborador = colaborador;
        String nomeCompleto = Arrays.stream(novoColaborador.getNomeCompleto().trim().split("\\s+"))
                .filter(palavra -> !palavrasEspeciais.contains(palavra.toLowerCase()))
                .collect(Collectors.joining(" "));
        System.out.println(nomeCompleto);

        String[] nomeCompletoLenght = nomeCompleto.split("\\s+");
        System.out.println(nomeCompletoLenght);

        String primerioNome = nomeCompleto.split("\\s+")[0];
        String ultimoNome = nomeCompletoLenght[nomeCompletoLenght.length - 1];
        String nomeMeio = "";
        String email;

        if (nomeCompletoLenght.length > 1) {
            nomeMeio = nomeCompletoLenght[1];
        }

        while (true) {
            if (!primerioNome.isEmpty() && !ultimoNome.isEmpty()) {
                email = primerioNome.toLowerCase() + ultimoNome.toLowerCase() + "@emailtest.com";

                if (!verificarEmail(email)){
                    novoColaborador.setEmailCorporativo(email);
                    System.out.println("Primeira opção");
                    break;

                } else if (verificarEmail(email) && !primerioNome.isEmpty() && !nomeMeio.isEmpty()) {
                    email = (primerioNome + "." + nomeMeio).toLowerCase() + "@emailtest.com";

                    if (!verificarEmail(email)) {
                        System.out.println("Segunda opção");
                        novoColaborador.setEmailCorporativo(email);
                        break;

                    } else if (verificarEmail(email) && !primerioNome.isEmpty() && !ultimoNome.isEmpty()) {
                        int random = new Random().nextInt(100) + 1;
                        email = (primerioNome + "." + ultimoNome).toLowerCase() + random + "@emailtest.com";

                        if (!verificarEmail(email)){
                            System.out.println("Terceira opção");
                            novoColaborador.setEmailCorporativo(email);
                            break;
                        }
                    }

                }
            }
        }

        return  repositoryColaborador.save(novoColaborador);
    }

    public Colaborador buscarColaboradorId(Long id){
        Optional<Colaborador> buscaColaborador = repositoryColaborador.findById(id);
        return buscaColaborador.get();
    }

    public Page<Colaborador> buscarTodosColaboradores(Pageable pageable){
        Page<Colaborador> listaColaboradores = repositoryColaborador.findAll(pageable);
        return listaColaboradores;
    }
}
