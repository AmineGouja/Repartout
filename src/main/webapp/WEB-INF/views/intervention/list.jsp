<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html><html><head><title>Interventions</title></head><body>

<h1>Interventions</h1>

<p><a href="<%=request.getContextPath()%>/">Accueil</a></p>
<p><a href="<%=request.getContextPath()%>/interventions/new">+ Nouvelle intervention</a></p>
<table border="1" cellpadding="6">
  <tr>
    <th>#</th><th>Date</th><th>Machine</th><th>Client</th>
    <th>Etat</th><th>Technicien</th><th>Actions</th>
  </tr>
  <%
    java.util.List<war.model.Intervention> list =
      (java.util.List<war.model.Intervention>) request.getAttribute("interventions");
    for (war.model.Intervention i : list) {
  %>
  <tr>
    <td><%= i.getNumeroIntervention() %></td>
    <td><%= i.getDateDemande() %></td>
    <td><%= i.getMachine()!=null ? i.getMachine().getNumeroSerie() : "-" %></td>
    <td><%= (i.getMachine()!=null && i.getMachine().getClient()!=null) ? i.getMachine().getClient().getNomEntreprise() : "-" %></td>
    <td><%= i.getEtat() %></td>
    <td><%= i.getNomTechnicien()!=null ? i.getNomTechnicien() : "-" %></td>
    <td>
      <!--  <a href="<%=request.getContextPath()%>/interventions/edit?id=<%=i.getId()%>">Modifier</a> | -->
      <a href="<%=request.getContextPath()%>/interventions/delete?id=<%=i.getId()%>">Supprimer</a>
    </td>
  </tr>
  <% } %>
</table>
</body></html>
