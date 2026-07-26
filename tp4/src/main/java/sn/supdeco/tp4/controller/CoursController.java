package sn.supdeco.tp4.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import sn.supdeco.tp4.model.Cours;
import sn.supdeco.tp4.model.CoursService;

import java.io.IOException;
import java.util.List;


@WebServlet("/cours")
public class CoursController extends HttpServlet {

    // Instance unique du service pour toute la durée de vie du servlet.
    private final CoursService coursService = new CoursService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "liste"; // action par défaut si aucun paramètre n'est fourni
        }

        switch (action) {
            case "nouveau":
                // Affiche le formulaire vide pour créer un nouveau cours.
                afficherFormulaire(request, response);
                break;

            case "modifier": {
                // Recharge le cours existant et pré-remplit le formulaire avec ses valeurs.
                int id = Integer.parseInt(request.getParameter("id"));
                Cours cours = coursService.trouverParId(id);
                request.setAttribute("cours", cours);
                afficherFormulaire(request, response);
                break;
            }

            case "supprimer": {
                // Suppression  
                int id = Integer.parseInt(request.getParameter("id"));
                coursService.supprimer(id);
                response.sendRedirect("cours?action=liste");
                break;
            }

            case "liste":
            default:
                afficherListe(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Nécessaire pour bien décoder les caractères accentués envoyés par le formulaire.
        request.setCharacterEncoding("UTF-8");

        String idParam = request.getParameter("id");
        String code = request.getParameter("code");
        String intitule = request.getParameter("intitule");
        String creditsParam = request.getParameter("credits");
        String enseignant = request.getParameter("enseignant");

        // Si un champ obligatoire est vide on réaffiche le formulaire
        // avec les valeurs déjà saisies et un message d'erreur au lieu d'enregistrer
        if (code == null || code.trim().isEmpty()
                || intitule == null || intitule.trim().isEmpty()
                || creditsParam == null || creditsParam.trim().isEmpty()
                || enseignant == null || enseignant.trim().isEmpty()) {

            int id = (idParam == null || idParam.isEmpty()) ? 0 : Integer.parseInt(idParam);
            Cours cours = new Cours(id, code, intitule, 0, enseignant);
            request.setAttribute("cours", cours);
            request.setAttribute("erreur", "Tous les champs sont obligatoires.");
            afficherFormulaire(request, response);
            return;
        }

  
        int id = (idParam == null || idParam.isEmpty()) ? 0 : Integer.parseInt(idParam);
        int credits = Integer.parseInt(creditsParam);

        Cours cours = new Cours(id, code, intitule, credits, enseignant);
        coursService.enregistrer(cours);

        response.sendRedirect("cours?action=liste");
    }

    
    private void afficherListe(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int page = 1;
        String pageParam = request.getParameter("page");
        if (pageParam != null && !pageParam.isEmpty()) {
            try {
                page = Integer.parseInt(pageParam);
            } catch (NumberFormatException e) {
                page = 1; 
            }
        }

        List<Cours> coursPage = coursService.listerPage(page);
        int nbPages = coursService.getNombreDePages();
        page = Math.max(1, Math.min(page, nbPages));

        request.setAttribute("coursList", coursPage);
        request.setAttribute("pageCourante", page);
        request.setAttribute("nbPages", nbPages);


        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/view/liste_cours.jsp");
        dispatcher.forward(request, response);
    }

    // Affiche le formulaire 
    private void afficherFormulaire(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/view/formulaire_cours.jsp");
        dispatcher.forward(request, response);
    }
}
