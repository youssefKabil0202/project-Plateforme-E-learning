package service;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import connexion.Connexion;
import dao.IDao;
import entities.Etudiant;

public class EtudiantService implements IDao<Etudiant> {

	FiliereService fs = null;

	public EtudiantService() {
		fs = new FiliereService();
	}

	@Override
	public boolean create(Etudiant o) {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String req = "INSERT INTO `etudiant` (`id`, `nom`, `prenom`, `dateNaissance`, filiere) VALUES (NULL, '"
				+ o.getNom() + "', '" + o.getPrenom() + "', '" + sdf.format(o.getDateNaissance()) + "', "
				+ o.getFiliere().getId() + ")";
		int etat = 0;
		try {
			Statement st = Connexion.getConnection().createStatement();
			etat = st.executeUpdate(req);

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return (etat == 0) ? false : true;
	}

	@Override
	public boolean delete(Etudiant o) {

		String req = "delete from etudiant where id = ?";
		int etat = 0;
		try {
			PreparedStatement ps = Connexion.getConnection().prepareStatement(req);
			ps.setInt(1, o.getId());
			etat = ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return (etat == 0) ? false : true;
	}

	@Override
	public boolean update(Etudiant o) {
		String req = "UPDATE `etudiant` SET `nom` = ?, `prenom` = ?, `dateNaissance` = ?, filiere = ? WHERE `id` = ?";
		int etat = 0;

		try {
			PreparedStatement ps = Connexion.getConnection().prepareStatement(req);
			ps.setString(1, o.getNom());
			ps.setString(2, o.getPrenom());
			ps.setDate(3, new Date(o.getDateNaissance().getTime()));
			ps.setInt(4, o.getFiliere().getId());
			ps.setInt(5, o.getId());

			ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return (etat == 0) ? false : true;
	}

	@Override
	public List<Etudiant> findAll() {
		List<Etudiant> etudiants = new ArrayList<Etudiant>();
		String req = "select * from etudiant";
		try {
			PreparedStatement ps = Connexion.getConnection().prepareStatement(req);
			ResultSet rs = ps.executeQuery();

			while (rs.next())
				etudiants.add(new Etudiant(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"),
						rs.getDate("dateNaissance"), fs.findById(rs.getInt("filiere"))));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return etudiants;
	}

	@Override
	public Etudiant findById(int id) {
		String req = "select * from etudiant where id  = ?";
		try {
			PreparedStatement ps = Connexion.getConnection().prepareStatement(req);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();

			if (rs.next())
				return new Etudiant(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"),
						rs.getDate("dateNaissance"), fs.findById(rs.getInt("filiere")));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;
	}
	
	
	
	public List<Etudiant> findBetweenDate(java.util.Date d1, java.util.Date d2) {
		List<Etudiant> etudiants = new ArrayList<Etudiant>();
		String req = "select * from etudiant where dateNaissance between ? and ?";
		try {
			PreparedStatement ps = Connexion.getConnection().prepareStatement(req);
			ps.setDate(1, new Date(d1.getTime()));
			ps.setDate(2, new Date(d2.getTime()));
			ResultSet rs = ps.executeQuery();

			while (rs.next())
				etudiants.add(new Etudiant(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"),
						rs.getDate("dateNaissance"), fs.findById(rs.getInt("filiere"))));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return etudiants;
	}

}
