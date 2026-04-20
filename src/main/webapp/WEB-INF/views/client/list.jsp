<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html><html><head><title>Clients</title></head><body>

<h1>Clients</h1>

<p><a href="<%=request.getContextPath()%>/">Accueil</a></p>
<p><a href="<%=request.getContextPath()%>/clients/new">+ Nouveau client</a></p>
<table border="1" cellpadding="6">
  <tr><th>ID</th><th>Numéro</th><th>Entreprise</th><th>Email</th><th>Téléphone</th><th>Actions</th></tr>
  <%
    java.util.List<war.model.Client> clients = (java.util.List<war.model.Client>) request.getAttribute("clients");
    for(war.model.Client c : clients){
  %>
  <tr>
    <td><%=c.getId()%></td>
    <td><%=c.getNumeroClient()%></td>
    <td><%=c.getNomEntreprise()%></td>
    <td><%=c.getEmail()%></td>
    <td><%=c.getTelephone()%></td>
    <td>
      <a href="<%=request.getContextPath()%>/clients/edit?id=<%=c.getId()%>">Modifier</a> |
      <a href="<%=request.getContextPath()%>/clients/delete?id=<%=c.getId()%>">Supprimer</a>
    </td>
  </tr>
  <% } %>
</table>
</body></html>
