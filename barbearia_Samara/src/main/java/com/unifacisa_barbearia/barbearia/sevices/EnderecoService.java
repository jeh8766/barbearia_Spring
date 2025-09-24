package com.unifacisa_barbearia.barbearia.sevices;

import com.unifacisa_barbearia.barbearia.entities.Endereco;
import com.unifacisa_barbearia.barbearia.repositories.EnderecoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnderecoService {

    @Autowired
    private EnderecoRepository enderecoRepository;

    public Endereco cadastrarEndereco(Endereco endereco) {
        return enderecoRepository.save(endereco);
    }

    public String removerEndereco(long id) {
        if (enderecoRepository.existsById(id)) {
            enderecoRepository.deleteById(id);
            return "Endereco removido com sucesso!";
        }
        return "Endereco não encontrado";
    }

    public String atualizarEndereco(long id, Endereco endereco) {
        if (enderecoRepository.existsById(id)) {
            enderecoRepository.save(endereco);
            return "Endereco Atualizado: \n" + endereco.toString();
        }
        return "Endereco não encontrado!";
    }

    public List<Endereco> listarEnderecos() {
        return enderecoRepository.findAll();
    }
}

