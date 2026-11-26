package tn.esprit.firstproject.service.interfaces;

import tn.esprit.firstproject.entities.Maintenance;
import java.util.List;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
public interface IMaintenanceService {

    public List<Maintenance> retrieveAllMaintenances();

    public Maintenance retrieveMaintenance(Long maintenanceId);

    public Maintenance addMaintenance(Maintenance maintenance);

    public void removeMaintenance(Long maintenanceId);

    public Maintenance modifyMaintenance(Maintenance maintenance);

    List<Maintenance> getMaintenancesByDateFinBetween(
            LocalDate date1, LocalDate date2);
}