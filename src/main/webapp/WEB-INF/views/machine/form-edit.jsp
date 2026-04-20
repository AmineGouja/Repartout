<%@ page contentType="text/html; charset=UTF-8" %>
<%
  war.model.Machine m = (war.model.Machine) request.getAttribute("machine");
  java.util.List<war.model.Client> clients = (java.util.List<war.model.Client>) request.getAttribute("clients");
%>
<!DOCTYPE html><html><head><title>Modifier machine</title></head><body>

<h1>Modifier machine</h1>

<form method="post" action="<%=request.getContextPath()%>/machines/update">
  <input type="hidden" name="id" value="<%=m.getId()%>">
  <p>N° série : <input name="numeroSerie" required value="<%=m.getNumeroSerie()%>"></p>
  <p>Marque / Modèle : <input name="marqueModele" value="<%=m.getMarqueModele()%>"></p>
  <p>Description : <input name="description" value="<%=m.getDescription()%>"></p>
  <p>Client :
    <select name="clientId" required>
      <% for (war.model.Client c : clients) { 
           boolean sel = (m.getClient()!=null && m.getClient().getId()==c.getId()); %>
        <option value="<%=c.getId()%>" <%= sel?"selected":"" %>><%=c.getNomEntreprise()%></option>
      <% } %>
    </select>
  </p>
  <p>Date de fabrication : <input type="date" name="dateFabrication" value="<%= m.getDateFabrication()!=null? m.getDateFabrication() : "" %>"></p>
  <p>Fin de maintenance : <input type="date" name="dateFinMaintenance" value="<%= m.getDateFinMaintenance()!=null? m.getDateFinMaintenance() : "" %>"></p>
  <p>Notes : <textarea name="notes"><%= m.getNotes()!=null? m.getNotes() : "" %></textarea></p>
  <button type="submit">Enregistrer</button>
  <a href="<%=request.getContextPath()%>/machines">Annuler</a>
</form>
</body></html>
