package br.edu.fatecpg;

import br.edu.fatecpg.model.Endereco;
import br.edu.fatecpg.repository.EnderecoRepository;
import br.edu.fatecpg.service.EnderecoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class CepBancoApplication implements CommandLineRunner {

    @Autowired
    private EnderecoRepository repository;

    @Autowired
    private EnderecoService enderecoService;


    public static void main(String[] args) {
        SpringApplication.run(CepBancoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        Endereco endereco1 = enderecoService.getEndereco("11706300");
        System.out.println(endereco1);

        Endereco endereco2 = enderecoService.getEndereco("11700100");
        System.out.println(endereco2);

        Endereco endereco3 = enderecoService.getEndereco("11705045");
        System.out.println(endereco3);

        if (!repository.existsByCep(endereco3.getCep())) {
            repository.save(endereco3);
            System.out.println("Endereço salvo com sucesso!");
        } else {
            System.out.println("Este endereço já foi registrado.");
        }

        List<Endereco> enderecos = repository.findAll();
        enderecos.forEach(System.out::println);
    }
}
