package com.unifacisa_barbearia.barbearia.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "Agendamentos")
public class Agendamento {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne @JoinColumn(name = "barbeiro_id")
    private Barbeiro barbeiro;

    private LocalDateTime dataHora;

    @ManyToOne @JoinColumn(name = "servico_id")
    private Servico servico;

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Agendamento: ").append(id);
        sb.append(" | Cliente= ").append(cliente);
        sb.append(" | Barbeiro= ").append(barbeiro);
        sb.append(" | Data e Hora= ").append(dataHora);
        sb.append(" | serviço= ").append(servico);
        return sb.toString();
    }

}
