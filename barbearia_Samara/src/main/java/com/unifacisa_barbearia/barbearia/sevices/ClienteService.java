package com.unifacisa_barbearia.barbearia.sevices;

import com.unifacisa_barbearia.barbearia.entities.Agendamento;
import com.unifacisa_barbearia.barbearia.entities.Cliente;
import com.unifacisa_barbearia.barbearia.entities.Servico;
import com.unifacisa_barbearia.barbearia.repositories.AgendamentoRepository;
import com.unifacisa_barbearia.barbearia.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public Cliente cadastrarCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public String removerCliente(long id) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);
            return "Cliente removido com sucesso!";
        }
        return "Cliente não encontrado";
    }

    public String atualizarCliente(long id, Cliente cliente) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.save(cliente);
            return "Cliente Atualizado: \n" + cliente.toString();
        }
        return "Cliente não encontrado!";
    }

    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }
}

