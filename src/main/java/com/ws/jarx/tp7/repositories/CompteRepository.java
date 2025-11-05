package com.ws.jarx.tp7.repositories;

import com.ws.jarx.tp7.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {
}
