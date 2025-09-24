package com.unifacisa_barbearia.barbearia.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity @Table(name = "Barbeiros")
public class Barbeiro {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    private String email;
    private String senha;

    @ManyToMany (mappedBy = "barbeiros")
    private List<Servico> servicos=new ArrayList<>();

    @OneToMany(mappedBy = "barbeiro", cascade = CascadeType.ALL)
   @JsonIgnore
    private List<Agendamento> agendamentos= new ArrayList<>();

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Barbeiro: ");
        sb.append("id=").append(id);
        sb.append(", nome='").append(nome).append('\'');
        sb.append(", email='").append(email).append('\'');
        sb.append(", senha='").append(senha).append('\'');
        sb.append(", servicos=").append(servicos);
        sb.append(", agendamentos=").append(agendamentos);
        return sb.toString();
    }
}
