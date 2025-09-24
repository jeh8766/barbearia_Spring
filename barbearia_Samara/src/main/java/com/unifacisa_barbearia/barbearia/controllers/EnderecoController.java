package com.unifacisa_barbearia.barbearia.controllers;

import com.unifacisa_barbearia.barbearia.entities.Endereco;
import com.unifacisa_barbearia.barbearia.sevices.EnderecoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/endereco")
public class EnderecoController {

    private EnderecoService enderecoService;

    public EnderecoController(EnderecoService enderecoService){
        this.enderecoService=enderecoService;
    }

    @PostMapping
    public Endereco cadastrarEndereco(@RequestBody Endereco endereco){
        return enderecoService.cadastrarEndereco(endereco);
    }

    @DeleteMapping("/{id}")
    public String removerEndereco(@PathVariable long id){
        return enderecoService.removerEndereco(id);
    }

    @GetMapping
    public List<Endereco> listarEnderecos(){
        return enderecoService.listarEnderecos();
    }

    @PutMapping("{id}")
    public String atualizarEnderecos(@PathVariable long id, @RequestBody Endereco endereco){
        return enderecoService.atualizarEndereco(id, endereco);
    }
}
