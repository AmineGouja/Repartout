package war.api;

import war.repo.*;
import war.model.*;
import war.api.dto.*;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;          
import jakarta.ws.rs.core.*;            
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonArray;

import java.util.List; import java.util.stream.Collectors;
import java.io.InputStream;
import java.net.URL;
import java.time.*;

@Path("/interventions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class InterventionResource {

  @Context
  private UriInfo uriInfo;

  @GET
  public List<InterventionDTO> list() {
    return new InterventionRepository().findAll().stream().map(InterventionResource::toDTO).collect(Collectors.toList());
  }

  @GET @Path("/{id}")
  public InterventionDTO byId(@PathParam("id") long id) {
    return toDTO(new InterventionRepository().findById(id));
  }

  @GET @Path("/{id}/machine")
  public MachineDTO machine(@PathParam("id") long id) {
    Intervention itv = new InterventionRepository().findById(id);
    return MachineResource.toDTO(itv.getMachine());
  }

  @PUT @Path("/{id}")
  public InterventionDTO update(@PathParam("id") long id, InterventionDTO in) {
    InterventionRepository repo = new InterventionRepository();
    Intervention itv = repo.findById(id);
    if (in.descriptionProbleme != null) itv.setDescriptionProbleme(in.descriptionProbleme);
    if (in.nomTechnicien != null) itv.setNomTechnicien(in.nomTechnicien);
    if (in.etat != null) itv.setEtat(EtatIntervention.valueOf(in.etat));
    if (in.dateInterventionPrevisionnelle != null) itv.setDateInterventionPrevisionnelle(in.dateInterventionPrevisionnelle);
    repo.save(itv);
    return toDTO(itv);
  }

  static InterventionDTO toDTO(Intervention i){
    if (i==null) return null;
    InterventionDTO d = new InterventionDTO();
    d.id = i.getId(); d.numeroIntervention = i.getNumeroIntervention();
    d.dateDemande = i.getDateDemande();
    d.dateInterventionPrevisionnelle = i.getDateInterventionPrevisionnelle();
    d.descriptionProbleme = i.getDescriptionProbleme();
    d.notes = i.getNotes();   
    d.nomTechnicien = i.getNomTechnicien();
    d.etat = i.getEtat()!=null? i.getEtat().name():null;
    if (i.getMachine()!=null){
      d.machineId = i.getMachine().getId();
      d.machineNumeroSerie = i.getMachine().getNumeroSerie();
      if (i.getMachine().getClient()!=null) d.clientNom = i.getMachine().getClient().getNomEntreprise();
    }
    return d;
  }
  
  
  @Context private jakarta.servlet.ServletContext sc;

  @POST @Path("{id}/telediag")
  @Produces(MediaType.APPLICATION_JSON)
  public Response integrateTelediag(@PathParam("id") long id, @QueryParam("file") String file) {
    Intervention itv = new InterventionRepository().findById(id);
    try (InputStream is = sc.getResourceAsStream("/fakeTelediagWebservice/" + file)) {
      if (is == null) return Response.status(404).entity("Fichier telediag introuvable").build();
      JsonObject td = Json.createReader(is).readObject();
      String serial = td.getJsonObject("equipment").getString("serialNumber");
      if (!serial.equals(itv.getMachine().getNumeroSerie()))
        return Response.status(409).entity("Numéro de série différent").build();
      long ts = td.getJsonNumber("timestamp").longValue();
      itv.setDateDemande(Instant.ofEpochMilli(ts).atZone(ZoneId.systemDefault()).toLocalDate());
      String sev = td.getString("severity");
      String desc = td.getJsonObject("fault").getString("description");
      itv.setDescriptionProbleme("[" + sev + "] " + desc);
      String det = td.getJsonObject("fault").getString("detectedBy");
      JsonArray actions = td.getJsonObject("fault").getJsonArray("suggestedActions");
      itv.setNotes("DetectedBy=" + det + " | Actions=" + actions.toString());
      new InterventionRepository().save(itv);
      return Response.ok(toDTO(itv)).build();
    } catch (Exception e) {
      return Response.serverError().entity("Erreur intégration telediag: " + e.getMessage()).build();
    }
  }


  
}
