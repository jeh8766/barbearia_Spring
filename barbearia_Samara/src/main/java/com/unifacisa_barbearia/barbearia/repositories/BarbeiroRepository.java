package com.unifacisa_barbearia.barbearia.repositories;

import com.unifacisa_barbearia.barbearia.entities.Barbeiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BarbeiroRepository extends JpaRepository<Barbeiro, Long> {
}
