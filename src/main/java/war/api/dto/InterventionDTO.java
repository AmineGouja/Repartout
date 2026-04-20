package war.api.dto;

import java.time.LocalDate;

public class InterventionDTO {
  public long id;
  public String numeroIntervention;
  public LocalDate dateDemande, dateInterventionPrevisionnelle;
  public String descriptionProbleme, nomTechnicien, etat, notes;
  public Long machineId;
  public String machineNumeroSerie, clientNom;
}
