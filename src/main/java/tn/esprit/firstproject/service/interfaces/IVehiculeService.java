package tn.esprit.firstproject.service.interfaces;

import tn.esprit.firstproject.entities.Vehicule;
import java.util.List;
import tn.esprit.firstproject.entities.CategorieVehicule;

public interface IVehiculeService {

    public List<Vehicule> retrieveAllVehicules();

    public Vehicule retrieveVehicule(Long vehiculeId);

    public Vehicule addVehicule(Vehicule vehicule);

    public void removeVehicule(Long vehiculeId);

    public Vehicule modifyVehicule(Vehicule vehicule);
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> getVehiculesByMarque(String marque);

    List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);

    List<Vehicule> getVehiculesDisponibles();


    List<Vehicule> getVehiculesByMarqueContaining(String marque);


    List<Vehicule> getVehiculesByModeleStartingWith(String modele);

    List<Vehicule> getVehiculesTarifSuperieur100();


    List<Vehicule> getVehiculesTarifInferieur50();


    List<Vehicule> getVehiculesTarifSuperieurOuEgal80();


    List<Vehicule> getVehiculesByMarqueDisponibles(String marque);


    List<Vehicule> getVehiculesSuvOuBerline();


    List<Vehicule> getVehiculesByMarqueTarifInferieur100(String marque);

    List<Vehicule> getVehiculesDisponiblesTarifAsc();


    List<Vehicule> getVehiculesTarifDesc();
}