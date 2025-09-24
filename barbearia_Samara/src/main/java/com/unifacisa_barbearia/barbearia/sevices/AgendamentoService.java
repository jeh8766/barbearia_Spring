package com.unifacisa_barbearia.barbearia.sevices;

import com.unifacisa_barbearia.barbearia.entities.Agendamento;
import com.unifacisa_barbearia.barbearia.repositories.AgendamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendamentoService {

    @Autowired
    private AgendamentoRepository agendamentoRepository;

    public Agendamento cadastrarAgendamento(Agendamento agendamento) {
        return agendamentoRepository.save(agendamento);
    }

    public String removerAgendamento(long id) {
        if (agendamentoRepository.existsById(id)) {
            agendamentoRepository.deleteById(id);
            return "Agendamento removido com sucesso!";
        }
        return "Agendamento não encontrado";
    }

    public String atualizarAgendamento(long id, Agendamento agendamento) {
        if (agendamentoRepository.existsById(id)) {
            agendamentoRepository.save(agendamento);
            return "Agendamento Atualizado: \n" + agendamento.toString();
        }
        return "Agendamento não encontrado!";
    }

    public List<Agendamento> listarAgendamentos() {
        return agendamentoRepository.findAll();
    }
}

