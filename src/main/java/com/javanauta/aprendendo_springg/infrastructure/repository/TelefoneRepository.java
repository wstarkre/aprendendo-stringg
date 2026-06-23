package com.javanauta.aprendendo_springg.infrastructure.repository;

import com.javanauta.aprendendo_springg.infrastructure.entity.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelefoneRepository extends JpaRepository<Telefone, Long> {
}
