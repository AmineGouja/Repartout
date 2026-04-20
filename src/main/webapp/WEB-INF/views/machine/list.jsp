<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html><html><head><title>Machines</title></head><body>

<h1>Machines</h1>

<p><a href="<%=request.getContextPath()%>/">Accueil</a></p>
<p><a href="<%=request.getContextPath()%>/machines/new">+ Nouvelle machine</a></p>
<table border="1" cellpadding="6">
  <tr><th>ID</th><th>N° série</th><th>Marque/Modèle</th><th>Client</th><th>Fin maintenance</th><th>Actions</th></tr>
  <%
    java.util.List<war.model.Machine> machines = (java.util.List<war.model.Machine>) request.getAttribute("machines");
    for (war.model.Machine m : machines) {
  %>
  <tr>
    <td><%= m.getId() %></td>
    <td><%= m.getNumeroSerie() %></td>
    <td><%= m.getMarqueModele() %></td>
    <td><%= m.getClient()!=null ? m.getClient().getNomEntreprise() : "-" %></td>
    <td><%= m.getDateFinMaintenance()!=null ? m.getDateFinMaintenance() : "-" %></td>
    <td>
      <a href="<%=request.getContextPath()%>/machines/edit?id=<%=m.getId()%>">Modifier</a> |
      <a href="<%=request.getContextPath()%>/machines/delete?id=<%=m.getId()%>">Supprimer</a>
    </td>
  </tr>
  <% } %>
</table>
</body></html>
