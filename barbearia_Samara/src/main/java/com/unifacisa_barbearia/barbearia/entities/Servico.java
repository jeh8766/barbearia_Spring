package com.unifacisa_barbearia.barbearia.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity @Table(name = "Servicos")
public class Servico {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nomeDoServico;
    private double valor;
    private int duracao;

    @ManyToMany @JoinTable(
            name = "servico_barbeiro",
            joinColumns = @JoinColumn(name = "servico_id"),
            inverseJoinColumns = @JoinColumn(name = "barbeiro_id")
    )
    @JsonIgnore
    private List<Barbeiro> barbeiros = new ArrayList<>();

    @OneToMany(mappedBy = "servico", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Agendamento> agendamentos= new ArrayList<>();

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Servico{");
        sb.append("id=").append(id);
        sb.append(", valor=").append(valor);
        sb.append(", duracao=").append(duracao);
        sb.append(", nomeDoServico='").append(nomeDoServico).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
