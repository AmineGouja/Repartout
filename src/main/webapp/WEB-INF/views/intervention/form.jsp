<%@ page contentType="text/html; charset=UTF-8" %>
<%
  war.model.Intervention itv = (war.model.Intervention) request.getAttribute("intervention");
  boolean edit = (itv != null);
  String action = edit ? (request.getContextPath()+"/interventions/update")
                       : (request.getContextPath()+"/interventions/create");
  java.util.List<war.model.Machine> machines =
      (java.util.List<war.model.Machine>) request.getAttribute("machines");
  war.model.EtatIntervention[] etats =
      (war.model.EtatIntervention[]) request.getAttribute("etats");
%>
<!DOCTYPE html><html><head><title><%= edit? "Modifier":"Nouvelle" %> intervention</title></head><body>
<h1><%= edit? "Modifier":"Nouvelle" %> intervention</h1>
<form method="post" action="<%= action %>">
  <% if (edit) { %>
    <p>N° intervention: <strong><%= itv.getNumeroIntervention() %></strong></p>
    <input type="hidden" name="id" value="<%= itv.getId() %>">
  <% } %>

  <p>Machine :
    <select name="machineId" required>
      <option value="">-- Choisir une machine --</option>
      <% for (war.model.Machine m : machines) { 
           boolean sel = edit && itv.getMachine()!=null && itv.getMachine().getId()==m.getId();
      %>
        <option value="<%=m.getId()%>" <%= sel?"selected":"" %>>
          <%= m.getNumeroSerie() %> — <%= m.getClient()!=null? m.getClient().getNomEntreprise():"-" %>
        </option>
      <% } %>
    </select>
  </p>

  <p>Description du problème : <br>
     <textarea name="descriptionProbleme" rows="4" cols="60"><%= edit? itv.getDescriptionProbleme():"" %></textarea>
  </p>

  <p>Date d’intervention prévisionnelle :
     <input type="date" name="dateInterventionPrevisionnelle"
            value="<%= edit && itv.getDateInterventionPrevisionnelle()!=null ? itv.getDateInterventionPrevisionnelle() : "" %>">
  </p>

  <p>Technicien : <input name="nomTechnicien" value="<%= edit? itv.getNomTechnicien():"" %>"></p>

  <p>Etat :
    <select name="etat" required>
      <% for (war.model.EtatIntervention e : etats) { 
           boolean sel = edit && e.equals(itv.getEtat());
      %>
        <option value="<%= e.name() %>" <%= sel?"selected":"" %>><%= e.name() %></option>
      <% } %>
    </select>
  </p>

  <p>Notes : <br>
     <textarea name="notes" rows="3" cols="60"><%= edit? itv.getNotes():"" %></textarea>
  </p>

  <button type="submit"><%= edit? "Enregistrer":"Créer" %></button>
  <a href="<%=request.getContextPath()%>/interventions">Annuler</a>
</form>
</body></html>
