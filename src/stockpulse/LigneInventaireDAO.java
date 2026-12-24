package stockpulse;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class LigneInventaireDAO {
        public void ajouter(LigneInventaire ligne) {
        	String sql = "INSERT INTO ligne_inventaire"+"(quantite_theorique,quantite_reelle)"+"VALUES(?,?)";
        	
        	try(Connection cnx = ConnexionDB.getConnection();PreparedStatement ps =cnx.prepareStatement(sql)){
        		ps.setInt(1, ligne.getQuantiteTheorique());
        		ps.setInt(2, ligne.getQuantiteReelle());
        		
        		ps.executeUpdate();
        		
        		System.out.println("ligne ajoutee avec sucees !");
        		
        		
        	}catch(SQLException e) {
        		System.out.println("Erreur INSERT : " + e.getMessage());
        		
        	}
        }
        
        public void afficherToutesLesLignes() {
        	String sql = "SELECT * FROM ligne_inventaire";
        	
        	try(Connection cnx = ConnexionDB.getConnection();Statement st = cnx.createStatement();ResultSet rs = st.executeQuery(sql)){
        		while(rs.next()) {
        			int id= rs.getInt("id");
        			int theorique = rs.getInt("quantite_theorique");
        			int reelle = rs.getInt("quantite_reelle");
        			System.out.println(
        	                "ID : " + id
        	                + " | Theorique : " + theorique
        	                + " | Reelle : " + reelle
        	                + " | Ecart : " + (reelle - theorique));
        			
        		}
        	} catch (SQLException e) {
                System.out.println("Erreur SELECT : " + e.getMessage());
            }
        	
        	
        }
        

public void modifier(int id, int theorique, int reelle) {

    String sql = "UPDATE ligne_inventaire "
            + "SET quantite_theorique = ?, "
            + "quantite_reelle = ? WHERE id = ?";

    try (Connection cnx = ConnexionDB.getConnection();
         PreparedStatement ps = cnx.prepareStatement(sql)) {

        ps.setInt(1, theorique);
        ps.setInt(2, reelle);
        ps.setInt(3, id);

        int lignesModifiees = ps.executeUpdate();

        if (lignesModifiees > 0) {
            System.out.println("Modification reussie !");
        } else {
            System.out.println("Aucune ligne trouvee avec ID : " + id);
        }

    } catch (SQLException e) {
        System.out.println("Erreur UPDATE : " + e.getMessage());
    }
}

public void supprimer(int id) {

    String sql = "DELETE FROM ligne_inventaire WHERE id = ?";

    try (Connection cnx = ConnexionDB.getConnection();
         PreparedStatement ps = cnx.prepareStatement(sql)) {

        // Remplacer le parametre ? par l'identifiant
        ps.setInt(1, id);

        // Executer la suppression
        int lignesSupprimees = ps.executeUpdate();

        if (lignesSupprimees > 0) {
            System.out.println("Suppression reussie !");
        } else {
            System.out.println("Aucune ligne trouvee avec ID : " + id);
        }

    } catch (SQLException e) {
        System.out.println("Erreur DELETE : " + e.getMessage());
    }
}



}
