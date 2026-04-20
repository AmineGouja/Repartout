<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>REPARTOUT — Accueil</title>
  <style>
    body { 
      font-family: sans-serif; 
      display:flex; 
      min-height:100vh; 
      align-items:center; 
      justify-content:center; 
      background:#f7f7f7; 
      margin:0;
    }
    .card { 
      background:#fff; 
      padding:28px; 
      border-radius:14px; 
      box-shadow:0 6px 20px rgba(0,0,0,0.08); 
      text-align:center; 
    }
    .card h1 { margin-top:0; }
    .actions { 
      display:flex; 
      gap:12px; 
      margin-top:18px; 
      justify-content:center; 
      flex-wrap:wrap; 
    }
    .btn { 
      text-decoration:none; 
      padding:12px 18px; 
      border-radius:10px; 
      border:1px solid #ddd; 
      display:inline-block; 
      color:#000;
    }
    .btn:hover { 
      box-shadow:0 4px 12px rgba(0,0,0,0.1); 
    }
    .topbar {
      position:fixed;
      top:10px;
      right:14px;
      font-size:14px;
    }
    .topbar a {
      color:#007bff;
      text-decoration:none;
      margin-left:6px;
    }
    .topbar a:hover {
      text-decoration:underline;
    }
    
    .topbar-left {
	  position:fixed;
	  top:10px;
	  left:14px;
	  font-size:14px;
	}
	.topbar-left h4 {
	  margin:0;
	  font-size:15px;
	}
	.topbar-left p {
	  margin:4px 0 0 0;
	}
    
  </style>
</head>
<body>

  <!-- TOP LEFT -->
	<div class="topbar-left">
	  <span style="font-size: 20px;"> Telediag : </span><br><br>
	  <span>Après avoir créer l'intervention correspondant à la machine de numéro A312102, écrire dans un terminal :</span><br>
	  <span>$ curl -X POST "http://localhost:8080/repartoutProject/api/interventions/1/telediag?file=telediag-sample.json"</span>
	</div>
  

  <!-- TOP RIGHT -->
  <div class="topbar">
    <span style="font-size: 20px;"> Outils Technicien : </span><br><br>
    <span> Liste Interventions : </span>
    <a href="<%=request.getContextPath()%>/api/interventions"><%=request.getContextPath()%>/api/interventions</a><br><br>
    <span><u>A copier-coller dans l'URL :</u></span><br>
    <span> Chemin vers la machine de la première intervention :<br> <%=request.getContextPath()%>/api/interventions/1/machine</span><br><br>
    <span> Chemin vers le client de la première machine:<br> <%=request.getContextPath()%>/api/machine/1/client</span>
  </div>
  
  <!-- MIDDLE -->
  <div class="card">
    <h1>REPARTOUT — Maintenance</h1>
    <p>Choisissez une section :</p>
    <div class="actions">
      <a class="btn" href="<%=request.getContextPath()%>/clients">Clients</a>
      <a class="btn" href="<%=request.getContextPath()%>/machines">Machines</a>
      <a class="btn" href="<%=request.getContextPath()%>/interventions">Interventions</a>
    </div>
  </div>
</body>
</html>
