package sn.supdeco.tp4.model;

import java.util.Collections;
import java.util.List;


public class CoursService {

    // Nombre de cours affichés par page 
    public static final int TAILLE_PAGE = 5;

    private final CoursDAO coursDAO = new CoursDAO();

    // Retourne tous les cours
    public List<Cours> listerTout() {
        return coursDAO.findAll();
    }

   
    public List<Cours> listerPage(int page) {
        List<Cours> tous = coursDAO.findAll();
        int nbPages = getNombreDePages();
        if (page < 1) {
            page = 1;
        } else if (page > nbPages) {
            page = nbPages;
        }

        int debut = (page - 1) * TAILLE_PAGE;
        int fin = Math.min(debut + TAILLE_PAGE, tous.size());

        if (debut >= tous.size() || debut < 0) {
            return Collections.emptyList();
        }
        return tous.subList(debut, fin);
    }

    //Calcule le nombre de pages nécessaires pour afficher tous les cours 
    public int getNombreDePages() {
        int total = coursDAO.findAll().size();
        return Math.max(1, (int) Math.ceil(total / (double) TAILLE_PAGE));
    }

    public Cours trouverParId(int id) {
        return coursDAO.findById(id);
    }

    public Cours enregistrer(Cours cours) {
        return coursDAO.save(cours);
    }

    public void supprimer(int id) {
        coursDAO.deleteById(id);
    }
}
