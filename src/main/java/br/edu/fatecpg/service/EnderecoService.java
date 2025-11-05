package br.edu.fatecpg.service;

import br.edu.fatecpg.model.Endereco;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class EnderecoService {
    ObjectMapper objectMapper = new ObjectMapper();

    public Endereco getEndereco(String cep) throws JsonProcessingException {
        String uri = "https://viacep.com.br/ws/"+cep+"/json/";
        RestTemplate restTemplate = new RestTemplate();
        String response = restTemplate.getForObject(uri, String.class);
        JsonNode rootNode = objectMapper.readTree(response);
        return objectMapper.treeToValue(rootNode, Endereco.class);
    }
}
