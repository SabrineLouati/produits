package com.sesame.produits;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitRepository repository;

    // Injection de dépendance par le constructeur
    public ProduitController(ProduitRepository repository) {
        this.repository = repository;
    }

    // Lister ou rechercher : GET /api/produits ou GET /api/produits?nom=Sty
    @GetMapping
    public List<Produit> lister(@RequestParam(required = false) String nom) {
        if (nom == null || nom.isBlank()) {
            return repository.findAll();
        }
        return repository.findByNomContainingIgnoreCase(nom);
    }

    // Lire un produit
    @GetMapping("/{id}")
    public ResponseEntity<Produit> lire(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Créer
    @PostMapping
    public ResponseEntity<Produit> creer(@Valid @RequestBody Produit produit) {
        produit.setId(null); // l'identifiant est attribué par la base
        Produit cree = repository.save(produit);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }

    // Modifier
    @PutMapping("/{id}")
    public ResponseEntity<Produit> modifier(@PathVariable Long id, @Valid @RequestBody Produit donnees) {
        Optional<Produit> existant = repository.findById(id);
        if (existant.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Produit p = existant.get();
        p.setNom(donnees.getNom());
        p.setPrix(donnees.getPrix());
        p.setStock(donnees.getStock());
        return ResponseEntity.ok(repository.save(p));
    }

    // Supprimer
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
