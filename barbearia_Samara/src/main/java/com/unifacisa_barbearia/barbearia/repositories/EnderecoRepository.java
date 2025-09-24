package com.unifacisa_barbearia.barbearia.repositories;

import com.unifacisa_barbearia.barbearia.entities.Barbeiro;
import com.unifacisa_barbearia.barbearia.entities.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}
