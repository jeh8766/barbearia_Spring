package com.unifacisa_barbearia.barbearia.sevices;

import com.unifacisa_barbearia.barbearia.entities.Servico;
import com.unifacisa_barbearia.barbearia.repositories.ServicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoService {

    @Autowired
    private ServicoRepository servicoRepository;

    public Servico cadastrarServico(Servico servico) {
        return servicoRepository.save(servico);
    }

    public String removerServico(long id) {
        if (servicoRepository.existsById(id)) {
            servicoRepository.deleteById(id);
            return "Servico removido com sucesso!";
        }
        return "Servico não encontrado";
    }

    public String atualizarServico(long id, Servico servico) {
        if (servicoRepository.existsById(id)) {
            servicoRepository.save(servico);
            return "Servico Atualizado: \n" + servico.toString();
        }
        return "Servico não encontrado!";
    }

    public List<Servico> listarServicos() {
        return servicoRepository.findAll();
    }
}

