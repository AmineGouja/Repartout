package war.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name="machines")
public class Machine {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  @Column(nullable=false, unique=true)
  private String numeroSerie;

  private String marqueModele;
  private String description;

  @ManyToOne(optional=false)
  private Client client;           // lien vers le client associé

  private LocalDate dateFabrication;
  private LocalDate dateFinMaintenance;
  private String notes;

  // getters/setters vides + constructeur vide
  public Machine() {}
  public long getId(){ return id; }
  public void setId(long id){ this.id = id; }
  public String getNumeroSerie(){ return numeroSerie; }
  public void setNumeroSerie(String v){ this.numeroSerie = v; }
  public String getMarqueModele(){ return marqueModele; }
  public void setMarqueModele(String v){ this.marqueModele = v; }
  public String getDescription(){ return description; }
  public void setDescription(String v){ this.description = v; }
  public Client getClient(){ return client; }
  public void setClient(Client c){ this.client = c; }
  public LocalDate getDateFabrication(){ return dateFabrication; }
  public void setDateFabrication(LocalDate d){ this.dateFabrication = d; }
  public LocalDate getDateFinMaintenance(){ return dateFinMaintenance; }
  public void setDateFinMaintenance(LocalDate d){ this.dateFinMaintenance = d; }
  public String getNotes(){ return notes; }
  public void setNotes(String v){ this.notes = v; }
}
