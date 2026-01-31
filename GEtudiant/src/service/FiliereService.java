package service;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connexion.Connexion;
import dao.IDao;
import entities.Etudiant;
import entities.Filiere;

public class FiliereService implements IDao<Filiere> {

    @Override
    public boolean create(Filiere o) {
        String req = "INSERT INTO `filiere` (`id`, `code`, `libelle`) VALUES (NULL, ?, ?) ";
        int etat = 0;
        try {
            PreparedStatement ps = Connexion.getConnection().prepareStatement(req);
            ps.setString(1, o.getCode());
            ps.setString(2, o.getLibelle());
            etat = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return (etat == 0) ? false : true;
    }

    @Override
    public boolean delete(Filiere o) {

        String req = "delete from filiere where id = ?";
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
    public boolean update(Filiere o) {
        String req = "UPDATE `filiere` SET `code` = ?, `libelle` = ? WHERE id = ? ";
        int etat = 0;
        try {
            PreparedStatement ps = Connexion.getConnection().prepareStatement(req);
            ps.setString(1, o.getCode());
            ps.setString(2, o.getLibelle());
            ps.setInt(3, o.getId());
            etat = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return (etat == 0) ? false : true;
    }

    @Override
    public List<Filiere> findAll() {
        List<Filiere> filieres = new ArrayList<Filiere>();
        String req = "select * from filiere";
        try {
            PreparedStatement ps = Connexion.getConnection().prepareStatement(req);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                filieres.add(new Filiere(rs.getInt("id"), rs.getString("code"), rs.getString("libelle")));
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        return filieres;
    }

    @Override
    public Filiere findById(int id) {
        String req = "select * from filiere where id = ?";
        try {
            PreparedStatement ps = Connexion.getConnection().prepareStatement(req);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Filiere(rs.getInt("id"), rs.getString("code"), rs.getString("libelle"));
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return null;
    }

}
