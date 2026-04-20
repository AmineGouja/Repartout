package war.model;

import jakarta.persistence.*;

@Entity
@Table(name = "clients")
public class Client {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String numeroClient;
    private String nomEntreprise;
    private String adresse;
    private String email;
    private String telephone;
    private String notes;

    public Client() {}
    public Client(long id, String numeroClient, String nomEntreprise, String adresse, String email, String telephone, String notes) {
        this.id = id; this.numeroClient = numeroClient; this.nomEntreprise = nomEntreprise;
        this.adresse = adresse; this.email = email; this.telephone = telephone; this.notes = notes;
    }
    // Getters/Setters…
    public long getId(){ return id; }
    public void setId(long id){ this.id = id; }
    public String getNumeroClient(){ return numeroClient; }
    public void setNumeroClient(String v){ this.numeroClient = v; }
    public String getNomEntreprise(){ return nomEntreprise; }
    public void setNomEntreprise(String v){ this.nomEntreprise = v; }
    public String getAdresse(){ return adresse; }
    public void setAdresse(String v){ this.adresse = v; }
    public String getEmail(){ return email; }
    public void setEmail(String v){ this.email = v; }
    public String getTelephone(){ return telephone; }
    public void setTelephone(String v){ this.telephone = v; }
    public String getNotes(){ return notes; }
    public void setNotes(String v){ this.notes = v; }
}

