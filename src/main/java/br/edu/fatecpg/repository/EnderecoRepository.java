package br.edu.fatecpg.repository;

import br.edu.fatecpg.model.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnderecoRepository extends JpaRepository<Endereco,Long> {

    boolean existsByCep(String cep);
}
