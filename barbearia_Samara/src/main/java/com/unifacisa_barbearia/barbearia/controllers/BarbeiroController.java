package com.unifacisa_barbearia.barbearia.controllers;

import com.unifacisa_barbearia.barbearia.entities.Barbeiro;
import com.unifacisa_barbearia.barbearia.entities.Cliente;
import com.unifacisa_barbearia.barbearia.sevices.BarbeiroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/barbeiro")
public class BarbeiroController {

    private BarbeiroService barbeiroService;

    public BarbeiroController(BarbeiroService barbeiroService){
        this.barbeiroService=barbeiroService;
    }

    @PostMapping
    public Barbeiro cadastrarBarbeiro(@RequestBody Barbeiro barbeiro){
        return barbeiroService.cadastrarBarbeiro(barbeiro);
    }

    @DeleteMapping("/{id}")
    public String removerBarbeiro(@PathVariable long id){
        return barbeiroService.removerBarbeiro(id);
    }

    @GetMapping
    public List<Barbeiro> listarBarbeiros(){
        return barbeiroService.listarBarbeiros();
    }

    @PutMapping("/{id}")
    public String atualizarBarbeiro(@PathVariable long id, @RequestBody Barbeiro barbeiro){
        return barbeiroService.atualizarBarbeiro(id, barbeiro);
    }
}
