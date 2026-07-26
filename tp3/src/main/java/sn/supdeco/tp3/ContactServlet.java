package sn.supdeco.tp3;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/contacts")
public class ContactServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession();
        List<Contact> contacts = (List<Contact>) session.getAttribute("contacts");

        // Si aucune liste n'existe encore dans la session on en crée une vide
        if (contacts == null) {
            contacts = new ArrayList<>();
            session.setAttribute("contacts", contacts);
        }

        String action = request.getParameter("action");
        if (action == null) {
            action = "liste"; // action par défaut
        }

        switch (action) {
            case "liste":
                afficherListe(response, contacts, null);
                break;

            case "ajouter":
                afficherFormulaire(response);
                break;

            case "supprimer": {
                String idParam = request.getParameter("id");
                if (idParam != null) {
                    int id = Integer.parseInt(idParam);
                    contacts.removeIf(c -> c.getId() == id);
                }
                response.sendRedirect("contacts?action=liste");
                break;
            }

            case "rechercher": {
                String motCle = request.getParameter("nom");
                afficherListe(response, contacts, motCle);
                break;
            }

            default:
                afficherListe(response, contacts, null);
                break;
        }
    }

    private void afficherListe(HttpServletResponse response, List<Contact> contacts, String motCle)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><head><meta charset='UTF-8'></head><body>");
        out.println("<h1>Liste des contacts</h1>");
        out.println("<a href='contacts?action=ajouter'>Ajouter un contact</a><br/><br/>");

        // Formulaire de recherche
        out.println("<form action='contacts' method='get'>");
        out.println("<input type='hidden' name='action' value='rechercher'/>");
        out.println("Rechercher par nom : <input type='text' name='nom' value='"
                + (motCle != null ? motCle : "") + "'/>");
        out.println("<input type='submit' value='Rechercher'/>");
        out.println("</form>");
        out.println("<a href='contacts?action=liste'>Réinitialiser</a><br/><br/>");

        // Filtrage si un mot-clé est présent
        List<Contact> contactsAffiches = contacts;
        if (motCle != null && !motCle.trim().isEmpty()) {
            contactsAffiches = contacts.stream()
                    .filter(c -> c.getNom().toLowerCase().contains(motCle.toLowerCase()))
                    .toList();
        }

        if (contactsAffiches.isEmpty()) {
            out.println("<p>Aucun contact trouvé.</p>");
        } else {
            out.println("<table border='1'>");
            out.println("<tr><th>Nom</th><th>Prénom</th><th>Téléphone</th><th>Email</th><th>Action</th></tr>");
            for (Contact c : contactsAffiches) {
                out.println("<tr>");
                out.println("<td>" + c.getNom() + "</td>");
                out.println("<td>" + c.getPrenom() + "</td>");
                out.println("<td>" + c.getTelephone() + "</td>");
                out.println("<td>" + c.getEmail() + "</td>");
                out.println("<td><a href='contacts?action=supprimer&id=" + c.getId() + "'>Supprimer</a></td>");
                out.println("</tr>");
            }
            out.println("</table>");
        }

        out.println("</body></html>");
    }

    private void afficherFormulaire(HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><head><meta charset='UTF-8'></head><body>");
        out.println("<h1>Ajouter un contact</h1>");
        out.println("<form action='contacts' method='post'>");
        out.println("Nom : <input type='text' name='nom'/><br/>");
        out.println("Prénom : <input type='text' name='prenom'/><br/>");
        out.println("Téléphone : <input type='text' name='telephone'/><br/>");
        out.println("Email : <input type='text' name='email'/><br/>");
        out.println("<input type='submit' value='Ajouter'/>");
        out.println("</form>");
        out.println("<br/><a href='contacts?action=liste'>Retour à la liste</a>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        List<Contact> contacts = (List<Contact>) session.getAttribute("contacts");

        if (contacts == null) {
            contacts = new ArrayList<>();
            session.setAttribute("contacts", contacts);
        }

        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String telephone = request.getParameter("telephone");
        String email = request.getParameter("email");

        if (nom == null || nom.trim().isEmpty()
                || prenom == null || prenom.trim().isEmpty()
                || telephone == null || telephone.trim().isEmpty()
                || email == null || email.trim().isEmpty()) {

            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            out.println("<html><body>");
            out.println("<p style='color:red;'>Erreur : tous les champs sont obligatoires.</p>");
            out.println("<a href='contacts?action=ajouter'>Retour au formulaire</a>");
            out.println("</body></html>");
            return;
        }

        // Génération d'un id unique via un compteur stocké en session
        Integer prochainId = (Integer) session.getAttribute("prochainId");
        if (prochainId == null) {
            prochainId = 1;
        }

        Contact contact = new Contact(prochainId, nom, prenom, telephone, email);
        contacts.add(contact);

        prochainId++;
        session.setAttribute("prochainId", prochainId);

        response.sendRedirect("contacts?action=liste");
    }
}
