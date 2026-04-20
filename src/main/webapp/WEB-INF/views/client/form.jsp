<!--
<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html><html><head><title>Nouveau client</title></head><body>

<h1>Nouveau client</h1>

<form method="post" action="<%=request.getContextPath()%>/clients/create">
  <p>Numéro client: <input name="numeroClient" required></p>
  <p>Nom entreprise: <input name="nomEntreprise" required></p>
  <p>Adresse: <input name="adresse"></p>
  <p>Email: <input name="email" type="email"></p>
  <p>Téléphone: <input name="telephone"></p>
  <p>Notes: <textarea name="notes"></textarea></p>
  <button type="submit">Enregistrer</button>
  <a href="<%=request.getContextPath()%>/clients">Annuler</a>
</form>

</body></html>
-->


<%@ page contentType="text/html; charset=UTF-8" %>
<%
  war.model.Client client = (war.model.Client) request.getAttribute("client");
  boolean edit = (client != null);
  String action = edit ? (request.getContextPath()+"/clients/update") : (request.getContextPath()+"/clients/create");
%>
<!DOCTYPE html><html><head><title><%= edit ? "Modifier" : "Nouveau" %> client</title></head><body>
<h1><%= edit ? "Modifier" : "Nouveau" %> client</h1>
<form method="post" action="<%= action %>">
  <% if (edit) { %>
    <input type="hidden" name="id" value="<%= client.getId() %>">
  <% } %>
  <p>Numéro client: <input name="numeroClient" required value="<%= edit? client.getNumeroClient() : "" %>"></p>
  <p>Nom entreprise: <input name="nomEntreprise" required value="<%= edit? client.getNomEntreprise() : "" %>"></p>
  <p>Adresse: <input name="adresse" value="<%= edit? client.getAdresse() : "" %>"></p>
  <p>Email: <input name="email" type="email" value="<%= edit? client.getEmail() : "" %>"></p>
  <p>Téléphone: <input name="telephone" value="<%= edit? client.getTelephone() : "" %>"></p>
  <p>Notes: <textarea name="notes"><%= edit? client.getNotes() : "" %></textarea></p>
  <button type="submit"><%= edit ? "Enregistrer" : "Créer" %></button>
  <a href="<%=request.getContextPath()%>/clients">Annuler</a>
</form>
</body></html>
