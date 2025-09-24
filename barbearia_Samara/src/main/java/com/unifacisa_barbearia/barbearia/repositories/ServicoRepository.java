package com.unifacisa_barbearia.barbearia.repositories;

import com.unifacisa_barbearia.barbearia.entities.Servico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicoRepository extends JpaRepository<Servico, Long> {
}
