package tn.esprit.firstproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.firstproject.entities.Vehicule;
import tn.esprit.firstproject.entities.CategorieVehicule;
import tn.esprit.firstproject.entities.StatutVehicule;

import java.util.List;
import java.math.BigDecimal;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Q1
    List<Vehicule> findByMarque(String marque);

    // Q2
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // Q3
    List<Vehicule> findByStatut(StatutVehicule statut);

    // Q5
    List<Vehicule> findByMarqueContaining(String marque);

    // Q6
    List<Vehicule> findByModeleStartingWith(String modele);

    // Q8
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Q9
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // Q10
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // Q11
    List<Vehicule> findByMarqueAndStatut(
            String marque, StatutVehicule statut);

    // Q12
    List<Vehicule> findByCategorieOrCategorie(
            CategorieVehicule categorie1, CategorieVehicule categorie2);

    // Q13
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(
            String marque, BigDecimal tarif);

    // Q17
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(
            StatutVehicule statut);

    // Q18
    List<Vehicule> findAllByOrderByTarifJournalierDesc();
}