package com.tp8.Tp8.repositories;

import com.tp8.Tp8.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {
    // Interface dédiée à l'accès aux comptes
}
