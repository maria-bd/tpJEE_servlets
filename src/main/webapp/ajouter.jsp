<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <title>Ajouter un étudiant</title>
  <style>
    body   { font-family: Arial, sans-serif; margin: 30px; }
    table  { border-collapse: collapse; margin-top: 10px; }
    th, td { border: 1px solid #999; padding: 6px 12px; }
    input, button { margin: 4px; padding: 5px; }
    #message { margin-top: 12px; font-weight: bold; }
  </style>
</head>
<body>
  <h1>Ajouter un étudiant</h1>

  <form action="ajouter" method="post">
    <input type="text" name="nom" placeholder="Nom">
    <input type="text" name="filiere" placeholder="Filière">
    <button type="submit">Ajouter</button>
  </form>

  <h2>Liste des étudiants</h2>
  <table>
    <tr><th>Id</th><th>Nom</th><th>Filière</th></tr>
    <c:forEach var="e" items="${applicationScope.etudiants}">
      <tr>
        <td>${e.key}</td>
        <td>${e.value.nom}</td>
        <td>${e.value.filiere}</td>
      </tr>
    </c:forEach>
  </table>
</body>
</html>