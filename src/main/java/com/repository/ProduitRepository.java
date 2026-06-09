package com.boutique.repository;

import com.boutique.model.Produit;
import java.util.Optional;

public interface ProduitRepository {
    Optional<Produit> findByReference(String reference);
}