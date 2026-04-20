package war.api;

import war.model.Client; import war.repo.ClientRepository; import war.api.dto.ClientDTO;
import jakarta.ws.rs.*; import jakarta.ws.rs.core.MediaType;

@Path("/clients")
@Produces(MediaType.APPLICATION_JSON)
public class ClientResource {

  @GET @Path("/{id}")
  public ClientDTO byId(@PathParam("id") long id) {
    return toDTO(new ClientRepository().findById(id));
  }

  static ClientDTO toDTO(Client c){
    if (c==null) return null;
    ClientDTO d = new ClientDTO();
    d.id = c.getId(); d.numeroClient = c.getNumeroClient();
    d.nomEntreprise = c.getNomEntreprise(); d.email = c.getEmail(); d.telephone = c.getTelephone();
    return d;
  }
}
