<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html><html><head><title>Nouvelle machine</title></head><body>

<h1>Nouvelle machine</h1>

<form method="post" action="<%=request.getContextPath()%>/machines/create">
  <p>Numéro de série : <input name="numeroSerie" required></p>
  <p>Marque / Modèle : <input name="marqueModele"></p>
  <p>Description : <input name="description"></p>
  <p>Client :
    <select name="clientId" required>
      <option value="">-- Sélectionner un client --</option>
      <%
        java.util.List<war.model.Client> clients = (java.util.List<war.model.Client>) request.getAttribute("clients");
        for (war.model.Client c : clients) {
      %>
        <option value="<%=c.getId()%>"><%=c.getNomEntreprise()%></option>
      <% } %>
    </select>
  </p>
  <p>Date de fabrication : <input type="date" name="dateFabrication"></p>
  <p>Fin de maintenance : <input type="date" name="dateFinMaintenance"></p>
  <p>Notes : <textarea name="notes"></textarea></p>
  <button type="submit">Enregistrer</button>
  <a href="<%=request.getContextPath()%>/machines">Annuler</a>
</form>
</body></html>
