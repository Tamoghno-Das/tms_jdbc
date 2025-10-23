package com.example.dao.impl;

import com.example.dao.TutorialDAO;
import com.example.exception.DatabaseOperationException;
import com.example.exception.TutorialNotFoundException;
import com.example.model.Tutorial;
import com.example.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TutorialDAOImpl implements TutorialDAO {

    @Override
    public void add(Tutorial tutorial) throws DatabaseOperationException {
        String sql = "INSERT INTO tutorials(id, title, author, url, published_date) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.makecon();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, tutorial.getId());
            ps.setString(2, tutorial.getTitle());
            ps.setString(3, tutorial.getAuthor());
            ps.setString(4, tutorial.getUrl() != null ? tutorial.getUrl() : null);

            if (tutorial.getPublishedDate() != null) {
                ps.setDate(5, Date.valueOf(tutorial.getPublishedDate()));
            } else {
                ps.setNull(5, java.sql.Types.DATE);
            }

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                throw new DatabaseOperationException("Error while adding tutorial, no rows affected");
            }

            System.out.println("Tutorial added successfully with ID " + tutorial.getId());

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DatabaseOperationException("Error while adding tutorial: " + e.getMessage(), e);
        }
    }



    @Override
    public Tutorial getTutorialById(int id) throws TutorialNotFoundException, DatabaseOperationException {
        String sql = "SELECT id, title, author, url, published_date FROM tutorials WHERE id = ?";

        try (Connection con = DBConnection.makecon();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Date date = rs.getDate("published_date");
                    LocalDate publishedDate = (date != null) ? date.toLocalDate() : null;

                    return new Tutorial(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getString("url"),
                            publishedDate
                    );
                } else {
                    throw new TutorialNotFoundException("Tutorial with ID " + id + " not found.");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DatabaseOperationException("Error fetching tutorial by ID: " + e.getMessage(), e);
        }
    }




    @Override
    public void updateTutorial(Tutorial tutorial) throws TutorialNotFoundException, DatabaseOperationException {
        String sql = "UPDATE tutorials SET title = ?, author = ?, url = ?, published_date = ? WHERE id = ?";

        try (Connection con = DBConnection.makecon();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, tutorial.getTitle());
            ps.setString(2, tutorial.getAuthor());
            ps.setString(3, tutorial.getUrl());
            ps.setDate(4, tutorial.getPublishedDate() != null ? Date.valueOf(tutorial.getPublishedDate()) : null);
            ps.setInt(5, tutorial.getId());

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                throw new TutorialNotFoundException("Tutorial with ID " + tutorial.getId() + " not found for update.");
            }

            System.out.println("Tutorial updated successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DatabaseOperationException("Error updating tutorial: " + e.getMessage(), e);
        }
    }


    @Override
    public void deleteTutorial(int id) throws TutorialNotFoundException, DatabaseOperationException {
        String sql = "DELETE FROM tutorials WHERE id = ?";

        try (Connection con = DBConnection.makecon();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 0) {
                throw new TutorialNotFoundException("Tutorial with ID " + id + " not found for deletion.");
            }

            IO.println("Tutorial deleted successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DatabaseOperationException("Error deleting tutorial: " + e.getMessage(), e);
        }
    }


    @Override
    public List<Tutorial> getAllTutorials() throws DatabaseOperationException {
        String sql = "SELECT id, title, author, url, published_date FROM tutorials";

        try (Connection con = DBConnection.makecon();
             PreparedStatement ps = con.prepareStatement(sql)) {

            try (ResultSet rs = ps.executeQuery()) {
                List<Tutorial> list = new ArrayList<>();
                while (rs.next()) {
                    Date date = rs.getDate("published_date");
                    LocalDate publishedDate = (date != null) ? date.toLocalDate() : null;

                    list.add(new Tutorial(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getString("url"),
                            publishedDate
                    ));
                }
                return list;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DatabaseOperationException("Error fetching all tutorials: " + e.getMessage(), e);
        }
    }

}

