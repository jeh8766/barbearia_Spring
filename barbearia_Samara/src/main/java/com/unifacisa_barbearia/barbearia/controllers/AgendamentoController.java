package com.unifacisa_barbearia.barbearia.controllers;

import com.unifacisa_barbearia.barbearia.entities.Agendamento;
import com.unifacisa_barbearia.barbearia.sevices.AgendamentoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agendamento")
public class AgendamentoController {

    private AgendamentoService agendamentoService;

    public AgendamentoController (AgendamentoService agendamentoService){
        this.agendamentoService=agendamentoService;
    }

    @PostMapping
    public Agendamento cadastrarAgendamento(@RequestBody Agendamento agendamento){
        return agendamentoService.cadastrarAgendamento(agendamento);
    }

    @DeleteMapping("/{id}")
    public String removerAgendamento(@PathVariable long id){
        return agendamentoService.removerAgendamento(id);
    }

    @GetMapping
    public List<Agendamento> listarAgendamentos(){
        return agendamentoService.listarAgendamentos();
    }

    @PutMapping("{id}")
    public String atualizarAgendamentos(@PathVariable long id, @RequestBody Agendamento agendamento){
        return agendamentoService.atualizarAgendamento(id, agendamento);
    }
}
