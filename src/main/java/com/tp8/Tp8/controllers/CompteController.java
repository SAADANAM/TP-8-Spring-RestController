package com.tp8.Tp8.controllers;


import com.tp8.Tp8.entities.Compte;
import com.tp8.Tp8.repositories.CompteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/banque")
public class CompteController {

    @Autowired
    private CompteRepository compteRepository;

    // READ: Obtenir la liste de tous les comptes (JSON et XML)
    @GetMapping(value = "/comptes", produces = { "application/json", "application/xml" })
    public List<Compte> getAllComptes() {
        return compteRepository.findAll();
    }

    // READ: Récupérer un compte par son identifiant (JSON et XML)
    @GetMapping(value = "/comptes/{id}", produces = { "application/json", "application/xml" })
    public ResponseEntity<Compte> getCompteById(@PathVariable Long compteId) {
        return compteRepository.findById(compteId)
                .map(compteTrouve -> ResponseEntity.ok().body(compteTrouve))
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE: Créer un nouveau compte (JSON et XML)
    @PostMapping(value = "/comptes", consumes = { "application/json", "application/xml" }, produces = { "application/json", "application/xml" })
    public ResponseEntity<Compte> createCompte(@RequestBody Compte nouveauCompte) {
        Compte savedCompte = compteRepository.save(nouveauCompte);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedCompte.getId())
                .toUri();
        return ResponseEntity.created(location).body(savedCompte);
    }

    // UPDATE: Mettre à jour un compte existant (JSON et XML)
    @PutMapping(value = "/comptes/{id}", consumes = { "application/json", "application/xml" }, produces = { "application/json", "application/xml" })
    public ResponseEntity<Compte> updateCompte(@PathVariable Long id, @RequestBody Compte compteMisAJour) {
        return compteRepository.findById(id)
                .map(compteExistant -> {
                    compteExistant.setSolde(compteMisAJour.getSolde());
                    compteExistant.setDateCreation(compteMisAJour.getDateCreation());
                    compteExistant.setType(compteMisAJour.getType());
                    Compte updatedCompte = compteRepository.save(compteExistant);
                    return ResponseEntity.ok().body(updatedCompte);
                }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Supprimer un compte existant
    @DeleteMapping("/comptes/{id}")
    public ResponseEntity<Void> deleteCompte(@PathVariable Long compteId) {
        return compteRepository.findById(compteId)
                .map(compteASupprimer -> {
                    compteRepository.delete(compteASupprimer);
                    return ResponseEntity.ok().<Void>build();
                }).orElse(ResponseEntity.notFound().build());
    }
}