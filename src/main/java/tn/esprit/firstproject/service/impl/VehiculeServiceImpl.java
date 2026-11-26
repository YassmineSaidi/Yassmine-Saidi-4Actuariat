package tn.esprit.firstproject.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.firstproject.entities.Vehicule;
import tn.esprit.firstproject.repository.VehiculeRepository;
import tn.esprit.firstproject.service.interfaces.IVehiculeService;

import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.firstproject.entities.Agence;
import tn.esprit.firstproject.entities.Equipement;
import tn.esprit.firstproject.repository.AgenceRepository;
import tn.esprit.firstproject.repository.EquipementRepository;
import tn.esprit.firstproject.entities.CategorieVehicule;
import tn.esprit.firstproject.entities.StatutVehicule;
import java.math.BigDecimal;
@Service
@AllArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    VehiculeRepository vehiculeRepository;
    AgenceRepository agenceRepository;

    EquipementRepository equipementRepository;

    public List<Vehicule> retrieveAllVehicules() {
        return vehiculeRepository.findAll();
    }

    public Vehicule retrieveVehicule(Long vehiculeId) {
        return vehiculeRepository.findById(vehiculeId).get();
    }

    public Vehicule addVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    public void removeVehicule(Long vehiculeId) {
        vehiculeRepository.deleteById(vehiculeId);
    }

    public Vehicule modifyVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();

        Agence agence = agenceRepository.findById(idAgence).get();

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();

        Equipement equipement = equipementRepository.findById(idEquipement).get();

        vehicule.getEquipements().add(equipement);

        return vehiculeRepository.save(vehicule);
    }
    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();

        Equipement equipement = equipementRepository.findById(idEquipement).get();

        vehicule.getEquipements().remove(equipement);

        return vehiculeRepository.save(vehicule);
    }


    @Override
    public List<Vehicule> getVehiculesByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getVehiculesDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> getVehiculesByMarqueContaining(String marque) {
        return vehiculeRepository.findByMarqueContaining(marque);
    }

    @Override
    public List<Vehicule> getVehiculesByModeleStartingWith(String modele) {
        return vehiculeRepository.findByModeleStartingWith(modele);
    }

    @Override
    public List<Vehicule> getVehiculesTarifSuperieur100() {
        return vehiculeRepository.findByTarifJournalierGreaterThan(
                BigDecimal.valueOf(100));
    }

    @Override
    public List<Vehicule> getVehiculesTarifInferieur50() {
        return vehiculeRepository.findByTarifJournalierLessThan(
                BigDecimal.valueOf(50));
    }

    @Override
    public List<Vehicule> getVehiculesTarifSuperieurOuEgal80() {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(
                BigDecimal.valueOf(80));
    }

    @Override
    public List<Vehicule> getVehiculesByMarqueDisponibles(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(
                marque, StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> getVehiculesSuvOuBerline() {
        return vehiculeRepository.findByCategorieOrCategorie(
                CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    @Override
    public List<Vehicule> getVehiculesByMarqueTarifInferieur100(String marque) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(
                marque, BigDecimal.valueOf(100));
    }

    @Override
    public List<Vehicule> getVehiculesDisponiblesTarifAsc() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(
                StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> getVehiculesTarifDesc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }
}