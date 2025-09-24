package com.unifacisa_barbearia.barbearia.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity @Table(name = "Endereco")
public class Endereco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @OneToOne @JoinColumn(name = "cliente_id", unique = true)
    @JsonIgnore
    private Cliente cliente;

    private String cidade;
    private String bairro;
    private String rua;
    private int numeroDaCasa;

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Endereco{");
        sb.append("id=").append(id);
        sb.append(", cidade='").append(cidade).append('\'');
        sb.append(", bairro='").append(bairro).append('\'');
        sb.append(", rua='").append(rua).append('\'');
        sb.append(", numeroDaCasa=").append(numeroDaCasa);
        sb.append('}');
        return sb.toString();
    }
}
