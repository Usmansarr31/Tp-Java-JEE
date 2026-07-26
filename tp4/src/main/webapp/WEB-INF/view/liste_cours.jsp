<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des cours - Supdeco</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 8px 12px; text-align: left; }
        th { background-color: #2e7d32; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
        a.button, button.button {
            padding: 4px 10px; margin-right: 4px; text-decoration: none;
            border-radius: 4px; color: white; border: none; cursor: pointer; font-size: 0.9em;
        }
        a.modifier { background-color: #1976d2; }
        a.supprimer { background-color: #c62828; }
        a.nouveau { background-color: #2e7d32; color: white; padding: 8px 16px; }
        .pagination { margin-top: 20px; }
        .pagination a, .pagination span {
            display: inline-block; padding: 6px 12px; margin-right: 4px;
            border: 1px solid #ccc; text-decoration: none; color: #333;
        }
        .pagination .active { background-color: #2e7d32; color: white; border-color: #2e7d32; }
    </style>
</head>
<body>
<h1>Liste des cours de Supdeco</h1>

<p><a class="button nouveau" href="cours?action=nouveau">+ Nouveau cours</a></p>

<c:choose>
    <c:when test="${empty coursList}">
        <p>Aucun cours trouvé.</p>
    </c:when>
    <c:otherwise>
        <table>
            <tr>
                <th>Id</th>
                <th>Code</th>
                <th>Intitulé</th>
                <th>Crédits</th>
                <th>Enseignant</th>
                <th>Actions</th>
            </tr>
            <c:forEach var="cours" items="${coursList}">
                <tr>
                    <td>${cours.id}</td>
                    <td>${cours.code}</td>
                    <td>${cours.intitule}</td>
                    <td>${cours.credits}</td>
                    <td>${cours.enseignant}</td>
                    <td>
                        <a class="button modifier" href="cours?action=modifier&amp;id=${cours.id}">Modifier</a>
                        <a class="button supprimer" href="cours?action=supprimer&amp;id=${cours.id}"
                           onclick="return confirm('Supprimer ce cours ?');">Supprimer</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>

<div class="pagination">
    <c:forEach begin="1" end="${nbPages}" var="p">
        <c:choose>
            <c:when test="${p == pageCourante}">
                <span class="active">${p}</span>
            </c:when>
            <c:otherwise>
                <a href="cours?action=liste&amp;page=${p}">${p}</a>
            </c:otherwise>
        </c:choose>
    </c:forEach>
</div>

</body>
</html>
