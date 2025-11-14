package com.gestionconsultations.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gestionconsultations.repository.medicamentRepository;
import com.gestionconsultations.Entity.Medicament;

/**
 * Service pour la gestion du stock des médicaments.
 */
@Service
public class StockService {

    private int stockLimit = 0;

    @Autowired
    private medicamentRepository medicamentRepository;

    /**
     * Vérifie si la quantité demandée est disponible.
     *
     * @param medicamentId identifiant du médicament
     * @param quantite quantité souhaitée
     * @return true si disponible
     */
    public boolean verifierStock(Long medicamentId, int quantite) {

        if (medicamentId == null || quantite <= 0) {
            return false;
        }

        Medicament med = medicamentRepository.findById(medicamentId).orElse(null);

        if (med == null) {
            return false;
        }

        return med.getStockActuel() >= quantite;
    }
}
