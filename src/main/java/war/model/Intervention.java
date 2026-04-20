package war.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name="interventions")
public class Intervention {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  @Column(nullable=false, unique=true, length=6) // ex: 250001
  private String numeroIntervention;

  private LocalDate dateDemande;
  @ManyToOne(optional=false) private Machine machine;

  @Column(length=1000) private String descriptionProbleme;
  private LocalDate dateInterventionPrevisionnelle;
  private String nomTechnicien;

  @Enumerated(EnumType.STRING)
  private EtatIntervention etat;

  @Column(length=2000) private String notes;

  // getters/setters + constructeur vide
  public Intervention() {}
  public long getId(){ return id; } public void setId(long id){ this.id=id; }
  public String getNumeroIntervention(){ return numeroIntervention; }
  public void setNumeroIntervention(String v){ this.numeroIntervention=v; }
  public LocalDate getDateDemande(){ return dateDemande; }
  public void setDateDemande(LocalDate d){ this.dateDemande=d; }
  public Machine getMachine(){ return machine; }
  public void setMachine(Machine m){ this.machine=m; }
  public String getDescriptionProbleme(){ return descriptionProbleme; }
  public void setDescriptionProbleme(String v){ this.descriptionProbleme=v; }
  public LocalDate getDateInterventionPrevisionnelle(){ return dateInterventionPrevisionnelle; }
  public void setDateInterventionPrevisionnelle(LocalDate d){ this.dateInterventionPrevisionnelle=d; }
  public String getNomTechnicien(){ return nomTechnicien; }
  public void setNomTechnicien(String v){ this.nomTechnicien=v; }
  public EtatIntervention getEtat(){ return etat; }
  public void setEtat(EtatIntervention e){ this.etat=e; }
  public String getNotes(){ return notes; }
  public void setNotes(String v){ this.notes=v; }
}
