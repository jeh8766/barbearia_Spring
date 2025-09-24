package com.unifacisa_barbearia.barbearia.controllers;

import com.unifacisa_barbearia.barbearia.entities.Servico;
import com.unifacisa_barbearia.barbearia.sevices.ServicoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servico")
public class ServicoController {

    private ServicoService servicoService;

    public ServicoController(ServicoService servicoService){
        this.servicoService=servicoService;
    }

    @PostMapping
    public Servico cadastrarServico(@RequestBody Servico servico){
        return servicoService.cadastrarServico(servico);
    }

    @DeleteMapping("/{id}")
    public String removerServico(@PathVariable long id){
        return servicoService.removerServico(id);
    }

    @GetMapping
    public List<Servico> listarServicos(){
        return servicoService.listarServicos();
    }

    @PutMapping("{id}")
    public String atualizarServicos(@PathVariable long id, @RequestBody Servico servico){
        return servicoService.atualizarServico(id, servico);
    }
}
