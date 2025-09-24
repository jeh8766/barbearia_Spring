package com.unifacisa_barbearia.barbearia.sevices;

import com.unifacisa_barbearia.barbearia.entities.Agendamento;
import com.unifacisa_barbearia.barbearia.entities.Barbeiro;
import com.unifacisa_barbearia.barbearia.entities.Cliente;
import com.unifacisa_barbearia.barbearia.repositories.AgendamentoRepository;
import com.unifacisa_barbearia.barbearia.repositories.BarbeiroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarbeiroService {

    @Autowired
    private BarbeiroRepository barbeiroRepository;

    public Barbeiro cadastrarBarbeiro(Barbeiro barbeiro){
        return barbeiroRepository.save(barbeiro);
    }

    public String removerBarbeiro(long id){
        if (barbeiroRepository.existsById(id)) {
            barbeiroRepository.deleteById(id);
            return "Barbeiro removido com sucesso!";
        }
        return "Barbeiro não encontrado";
    }

    public String atualizarBarbeiro(long id, Barbeiro barbeiro) {
        if (barbeiroRepository.existsById(id)) {
            barbeiroRepository.save(barbeiro);
            return "Barbeiro Atualizado: \n" + barbeiro.toString();
        }
        return "barbeiro não encontrado!";
    }

    public List<Barbeiro> listarBarbeiros(){
        return barbeiroRepository.findAll();
    }

}
