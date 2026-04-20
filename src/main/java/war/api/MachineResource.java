package war.api;

import war.repo.*; import war.model.*; import war.api.dto.*;
import jakarta.ws.rs.*; import jakarta.ws.rs.core.MediaType;

@Path("/machines")
@Produces(MediaType.APPLICATION_JSON)
public class MachineResource {

  @GET @Path("/{id}")
  public MachineDTO byId(@PathParam("id") long id) {
    return toDTO(new MachineRepository().findById(id));
  }

  @GET @Path("/{id}/client")
  public ClientDTO client(@PathParam("id") long id) {
    Machine m = new MachineRepository().findById(id);
    return ClientResource.toDTO(m.getClient());
  }

  static MachineDTO toDTO(Machine m){
    if (m==null) return null;
    MachineDTO d = new MachineDTO();
    d.id = m.getId(); d.numeroSerie = m.getNumeroSerie();
    d.marqueModele = m.getMarqueModele(); d.description = m.getDescription();
    if (m.getClient()!=null){ d.clientId = m.getClient().getId(); d.clientNom = m.getClient().getNomEntreprise(); }
    return d;
  }
}
