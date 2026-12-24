
package stockpulse;

// =====================================================
// 1. IMPORTATION DES BIBLIOTHEQUES
// =====================================================

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        // =====================================================
        // 2. INITIALISATION
        // =====================================================

        // Scanner : permet de lire les donnees de l'utilisateur
        Scanner clavier = new Scanner(System.in);

        // Collection : liste contenant des objets LigneInventaire
        // Gener icite : la liste accepte uniquement LigneInventaire
        List<LigneInventaire> lignes = new ArrayList<>();

        System.out.println("=== StockPulse : Inventaire ===");

        // =====================================================
        // 3. SAISIE ET VALIDATION DES QUANTITES
        // =====================================================

        try {

            System.out.print("Quantite theorique : ");
            int theorique = Integer.parseInt(clavier.nextLine());

            System.out.print("Quantite reelle : ");
            int reelle = Integer.parseInt(clavier.nextLine());

            // Verification : les quantites ne doivent pas etre negatives
            if (theorique < 0 || reelle < 0) {

                System.out.println(
                    "Erreur : les quantites doivent etre positives ou nulles."
                );

            } else {

                // =====================================================
                // 4. PROGRAMMATION ORIENTEE OBJET
                // =====================================================

                // Creation d'un inventaire avec un ID et la date actuelle
                Inventaire inventaire =
                        new Inventaire(1, LocalDate.now());

                // Ajout d'une ligne a l'inventaire
                inventaire.ajouterLigne(theorique, reelle);

                // Affichage des ecarts entre quantites
                inventaire.afficherEcarts();

                // =====================================================
                // 5. GENERICITE ET CLASSE ANONYME
                // =====================================================

                // Implementation de l'interface generique
                // CritereInventaire avec une classe anonyme
                CritereInventaire<LigneInventaire> critere =
                        new CritereInventaire<LigneInventaire>() {

                    @Override
                    public boolean tester(LigneInventaire ligne) {

                        // true si un ecart existe
                        return ligne.getEcart() != 0;
                    }
                };

                // =====================================================
                // 6. EXPRESSION LAMBDA
                // =====================================================

                // Critere qui detecte un manque de stock
                // Un manque existe si l'ecart est negatif
                CritereInventaire<LigneInventaire> critereManque =
                        ligne -> ligne.getEcart() < 0;

                // =====================================================
                // 7. CREATION D'UNE LIGNE D'INVENTAIRE
                // =====================================================

                LigneInventaire ligneTest =
                        new LigneInventaire(theorique, reelle);

                // Ajout de l'objet dans la collection
                lignes.add(ligneTest);
             // =====================================================
             // INSERTION DANS MYSQL AVEC JDBC ET DAO
             // =====================================================

             // Creation de l'objet DAO
             LigneInventaireDAO dao = new LigneInventaireDAO();

             // Insertion dans la base de donnees
             dao.ajouter(ligneTest);
             dao.afficherToutesLesLignes();
             dao.modifier(3, 50, 55);
             dao.afficherToutesLesLignes();
             dao.supprimer(1);
             dao.supprimer(2);
             dao.afficherToutesLesLignes();

                System.out.println(
                    "Nombre de lignes : " + lignes.size()
                );

                // =====================================================
                // 8. STREAM API : ANALYSE DE L'INVENTAIRE
                // =====================================================

                // Compter les lignes qui possedent un ecart
                long nbEcart = lignes.stream()
                        .filter(ligne -> ligne.getEcart() != 0)
                        .count();

                System.out.println(
                    "Nombre d'ecarts : " + nbEcart
                );

                // Compter les lignes avec un manque
                long nbManquant = lignes.stream()
                        .filter(ligne -> ligne.getEcart() < 0)
                        .count();

                System.out.println(
                    "Nombre de manques : " + nbManquant
                );

                // Calculer la quantite totale manquante
                // On transforme les ecarts negatifs en valeurs positives
                int totalManquant = lignes.stream()
                        .filter(ligne -> ligne.getEcart() < 0)
                        .mapToInt(ligne -> -ligne.getEcart())
                        .sum();

                System.out.println(
                    "Quantite totale manquante : " + totalManquant
                );

                // =====================================================
                // 9. TEST DES CRITERES GENERIQUES
                // =====================================================

                // Verification de la presence d'un ecart
                System.out.println(
                    "Presence d'un ecart : "
                    + critere.tester(ligneTest)
                );

                // Verification de la presence d'un manque
                System.out.println(
                    "Presence d'un manque : "
                    + critereManque.tester(ligneTest)
                );

                // =====================================================
                // 10. GESTION DES RAPPORTS ET SERIALISATION
                // =====================================================

                RapportService rapport = new RapportService();

                // Exporter le rapport dans un fichier
                rapport.exportRapport();

                // Lire le rapport enregistre
                rapport.LireRapport();

                // Sauvegarder l'inventaire dans un fichier
                rapport.sauvegarderInventaire(inventaire);

                // Charger l'inventaire sauvegarde
                rapport.chargerInventaire();

            }

        } catch (NumberFormatException e) {

            // Gestion des erreurs de saisie
            System.out.println(
                "Erreur : veuillez entrer des nombres entiers !"
            );
        }

        // =====================================================
        // 11. CONNEXION A LA BASE DE DONNEES AVEC JDBC
        // =====================================================

        // try-with-resources ferme automatiquement la connexion
        try (Connection cnx = ConnexionDB.getConnection()) {

            if (cnx != null) {
                System.out.println("Test JDBC termine avec succes !");
            }

        } catch (SQLException e) {

            System.out.println(
                "Erreur JDBC : " + e.getMessage()
            );
        }
        
    

        // =====================================================
        // 12. FERMETURE DU SCANNER
        // =====================================================

        clavier.close();

        System.out.println("=== Fin du programme StockPulse ===");
    }
}
