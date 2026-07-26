<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>${empty cours.id ? 'Nouveau cours' : 'Modifier le cours'} - Supdeco</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        form { max-width: 400px; }
        label { display: block; margin-top: 12px; font-weight: bold; }
        input[type=text], input[type=number] {
            width: 100%; padding: 6px; margin-top: 4px; box-sizing: border-box;
        }
        input[type=submit] {
            margin-top: 20px; padding: 8px 20px; background-color: #2e7d32;
            color: white; border: none; border-radius: 4px; cursor: pointer;
        }
        .erreur { color: #c62828; font-weight: bold; }
        .retour { display: inline-block; margin-top: 16px; }
    </style>
</head>
<body>

<h1><c:choose>
    <c:when test="${empty cours.id}">Nouveau cours</c:when>
    <c:otherwise>Modifier le cours</c:otherwise>
</c:choose></h1>

<c:if test="${not empty erreur}">
    <p class="erreur">${erreur}</p>
</c:if>

<form action="cours" method="post">
    <input type="hidden" name="id" value="${cours.id}"/>

    <label for="code">Code</label>
    <input type="text" id="code" name="code" value="${cours.code}" required/>

    <label for="intitule">Intitulé</label>
    <input type="text" id="intitule" name="intitule" value="${cours.intitule}" required/>

    <label for="credits">Crédits</label>
    <input type="number" id="credits" name="credits" value="${cours.credits}" min="1" required/>

    <label for="enseignant">Enseignant</label>
    <input type="text" id="enseignant" name="enseignant" value="${cours.enseignant}" required/>

    <input type="submit" value="Enregistrer"/>
</form>

<a class="retour" href="cours?action=liste">&larr; Retour à la liste</a>

</body>
</html>
