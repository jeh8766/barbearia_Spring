package com.unifacisa_barbearia.barbearia.controllers;

import com.unifacisa_barbearia.barbearia.entities.Cliente;
import com.unifacisa_barbearia.barbearia.sevices.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    private ClienteService clienteService;

    public ClienteController(ClienteService clienteService){
        this.clienteService=clienteService;
    }

    @PostMapping
    public Cliente cadastrarCliente(@RequestBody Cliente cliente){
        return clienteService.cadastrarCliente(cliente);
    }

    @DeleteMapping("/{id}")
    public String removerCliente(@PathVariable long id){
        return clienteService.removerCliente(id);
    }

    @GetMapping
    public List<Cliente> listarClientes(){
        return clienteService.listarClientes();
    }

    @PutMapping("/{id}")
    public String atualizarClientes(@PathVariable long id, @RequestBody Cliente cliente){
        return clienteService.atualizarCliente(id, cliente);
    }
}
