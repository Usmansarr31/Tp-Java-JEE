package sn.supdeco.tp4.model;

import java.util.ArrayList;
import java.util.List;

//DAO (Data Access Object) c'est une couche ppour avoir acces aux données

public class CoursDAO {

    private final List<Cours> cours = new ArrayList<>();

    // Compteur utilisé pour générer un id unique à chaque nouveau cours.
    private int prochainId = 1;

    // Jeu de données de départ, pour avoir de quoi tester la pagination (5 cours/page).
    public CoursDAO() {
        save(new Cours(0, "INFO101", "Algorithmique", 4, "M. Diop"));
        save(new Cours(0, "INFO102", "Programmation Java", 5, "Mme Sarr"));
        save(new Cours(0, "INFO103", "Bases de données", 4, "M. Ndiaye"));
        save(new Cours(0, "INFO104", "Réseaux informatiques", 3, "M. Fall"));
        save(new Cours(0, "INFO105", "Systèmes d'exploitation", 3, "Mme Ba"));
        save(new Cours(0, "INFO106", "Génie logiciel", 4, "M. Diallo"));
        save(new Cours(0, "INFO107", "Développement Web", 5, "Mme Diagne"));
        save(new Cours(0, "INFO108", "Structures de données", 4, "M. Sow"));
        save(new Cours(0, "INFO109", "Programmation orientée objet", 4, "M. Diop"));
        save(new Cours(0, "INFO110", "Sécurité informatique", 3, "M. Kane"));
        save(new Cours(0, "INFO111", "Intelligence artificielle", 4, "Mme Sy"));
        save(new Cours(0, "INFO112", "Gestion de projet", 2, "M. Toure"));
    }

    //Retourne la liste complète des cours 
    public List<Cours> findAll() {
        return cours;
    }

    // Recherche un cours par son id
    public Cours findById(int id) {
        for (Cours c : cours) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    
    public Cours save(Cours c) {
        if (c.getId() == 0) {
            c.setId(prochainId++);
            cours.add(c);
        } else {
            Cours existant = findById(c.getId());
            if (existant != null) {
                existant.setCode(c.getCode());
                existant.setIntitule(c.getIntitule());
                existant.setCredits(c.getCredits());
                existant.setEnseignant(c.getEnseignant());
            } else {
                cours.add(c);
            }
        }
        return c;
    }

    // Supprime par son id
    public void deleteById(int id) {
        cours.removeIf(c -> c.getId() == id);
    }
}
