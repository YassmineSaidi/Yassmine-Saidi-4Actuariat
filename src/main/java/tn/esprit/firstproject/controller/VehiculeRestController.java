package tn.esprit.firstproject.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.firstproject.entities.Vehicule;
import tn.esprit.firstproject.service.interfaces.IVehiculeService;

import java.util.List;
import tn.esprit.firstproject.entities.CategorieVehicule;
@Tag(name = "Gestion des vehicules")
@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeRestController {

    IVehiculeService vehiculeService;

    @Operation(description = "Récupérer tous les vehicules")
    @GetMapping("/retrieve-all-vehicules")
    public List<Vehicule> getVehicules() {
        return vehiculeService.retrieveAllVehicules();
    }

    @Operation(description = "Récupérer un vehicule par son identifiant")
    @GetMapping("/retrieve-vehicule/{vehicule-id}")
    public Vehicule retrieveVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        return vehiculeService.retrieveVehicule(vehiculeId);
    }

    @Operation(description = "Ajouter un vehicule")
    @PostMapping("/add-vehicule")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @Operation(description = "Supprimer un vehicule")
    @DeleteMapping("/remove-vehicule/{vehicule-id}")
    public void removeVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        vehiculeService.removeVehicule(vehiculeId);
    }

    @Operation(description = "Modifier un vehicule")
    @PutMapping("/modify-vehicule")
    public Vehicule modifyVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifyVehicule(vehicule);
    }
    @Operation(description = "Affecter un vehicule à une agence")
    @PutMapping("/affecter-vehicule/{vehicule-id}/{agence-id}")
    public Vehicule affecterVehicule(
            @PathVariable("vehicule-id") Long vehiculeId,
            @PathVariable("agence-id") Long agenceId) {

        return vehiculeService.affecterVehicule(vehiculeId, agenceId);
    }

    @Operation(description = "Affecter un equipement à un vehicule")
    @PutMapping("/affecter-equipement/{vehicule-id}/{equipement-id}")
    public Vehicule affecterEquipement(
            @PathVariable("vehicule-id") Long vehiculeId,
            @PathVariable("equipement-id") Long equipementId) {

        return vehiculeService.affecterEquipement(vehiculeId, equipementId);
    }

    @Operation(description = "Désaffecter un equipement d'un vehicule")
    @PutMapping("/desaffecter-equipement/{vehicule-id}/{equipement-id}")
    public Vehicule desaffecterEquipement(
            @PathVariable("vehicule-id") Long vehiculeId,
            @PathVariable("equipement-id") Long equipementId) {

        return vehiculeService.desaffecterEquipement(vehiculeId, equipementId);
    }
    @Operation(description = "Rechercher les vehicules par marque")
    @GetMapping("/by-marque/{marque}")
    public List<Vehicule> getVehiculesByMarque(@PathVariable String marque) {
        return vehiculeService.getVehiculesByMarque(marque);
    }

    @Operation(description = "Rechercher les vehicules par categorie")
    @GetMapping("/by-categorie/{categorie}")
    public List<Vehicule> getVehiculesByCategorie(
            @PathVariable CategorieVehicule categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }


    @Operation(description = "Rechercher les vehicules disponibles")
    @GetMapping("/disponibles")
    public List<Vehicule> getVehiculesDisponibles() {
        return vehiculeService.getVehiculesDisponibles();
    }


    @Operation(description = "Rechercher par marque contenant une chaine")
    @GetMapping("/marque-containing/{marque}")
    public List<Vehicule> getVehiculesByMarqueContaining(
            @PathVariable String marque) {
        return vehiculeService.getVehiculesByMarqueContaining(marque);
    }


    @Operation(description = "Rechercher par modele commençant par une chaine")
    @GetMapping("/modele-starting-with/{modele}")
    public List<Vehicule> getVehiculesByModeleStartingWith(
            @PathVariable String modele) {
        return vehiculeService.getVehiculesByModeleStartingWith(modele);
    }

    @Operation(description = "Rechercher les vehicules de tarif superieur à 100 DT")
    @GetMapping("/tarif-superieur-100")
    public List<Vehicule> getVehiculesTarifSuperieur100() {
        return vehiculeService.getVehiculesTarifSuperieur100();
    }


    @Operation(description = "Rechercher les vehicules de tarif inferieur à 50 DT")
    @GetMapping("/tarif-inferieur-50")
    public List<Vehicule> getVehiculesTarifInferieur50() {
        return vehiculeService.getVehiculesTarifInferieur50();
    }


    @Operation(description = "Rechercher les vehicules de tarif superieur ou egal à 80 DT")
    @GetMapping("/tarif-superieur-ou-egal-80")
    public List<Vehicule> getVehiculesTarifSuperieurOuEgal80() {
        return vehiculeService.getVehiculesTarifSuperieurOuEgal80();
    }


    @Operation(description = "Rechercher les vehicules disponibles par marque")
    @GetMapping("/marque-disponible/{marque}")
    public List<Vehicule> getVehiculesByMarqueDisponibles(
            @PathVariable String marque) {
        return vehiculeService.getVehiculesByMarqueDisponibles(marque);
    }


    @Operation(description = "Rechercher les vehicules SUV ou BERLINE")
    @GetMapping("/suv-ou-berline")
    public List<Vehicule> getVehiculesSuvOuBerline() {
        return vehiculeService.getVehiculesSuvOuBerline();
    }


    @Operation(description = "Rechercher par marque et tarif inferieur à 100 DT")
    @GetMapping("/marque-tarif-inferieur-100/{marque}")
    public List<Vehicule> getVehiculesByMarqueTarifInferieur100(
            @PathVariable String marque) {
        return vehiculeService.getVehiculesByMarqueTarifInferieur100(marque);
    }


    @Operation(description = "Afficher les vehicules disponibles par tarif croissant")
    @GetMapping("/disponibles-tarif-asc")
    public List<Vehicule> getVehiculesDisponiblesTarifAsc() {
        return vehiculeService.getVehiculesDisponiblesTarifAsc();
    }


    @Operation(description = "Afficher les vehicules par tarif decroissant")
    @GetMapping("/tarif-desc")
    public List<Vehicule> getVehiculesTarifDesc() {
        return vehiculeService.getVehiculesTarifDesc();
    }
}