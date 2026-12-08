package com.sesame.produits;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Long> {

    // Produits dont le nom contient le texte donné (sans tenir compte de la casse)
    List<Produit> findByNomContainingIgnoreCase(String nom);
}
