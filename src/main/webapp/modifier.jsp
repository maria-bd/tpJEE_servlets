<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <title>Modifier un étudiant</title>
  <style>
    body   { font-family: Arial, sans-serif; margin: 30px; }
    table  { border-collapse: collapse; margin-top: 10px; }
    th, td { border: 1px solid #999; padding: 6px 12px; }
    input, button { margin: 4px; padding: 5px; }
    #message { margin-top: 12px; font-weight: bold; }
  </style>
</head>
<body>
  <h1>Modifier un étudiant</h1>

  <input type="text" id="id" placeholder="Id">
  <input type="text" id="nom" placeholder="Nouveau nom">
  <input type="text" id="filiere" placeholder="Nouvelle filière">
  <button type="button" onclick="modifier()">Modifier</button>
  <div id="message"></div>

  <script>
    function modifier() {
      const id = document.getElementById("id").value;
      const nom = document.getElementById("nom").value;
      const filiere = document.getElementById("filiere").value;

      const url = "modifier?id=" + encodeURIComponent(id)
                + "&nom=" + encodeURIComponent(nom)
                + "&filiere=" + encodeURIComponent(filiere);

      fetch(url, { method: "PUT" })
        .then(reponse => reponse.text().then(texte => {
          document.getElementById("message").textContent =
            reponse.status + " : " + texte;
        }));
    }
  </script>
</body>
</html>