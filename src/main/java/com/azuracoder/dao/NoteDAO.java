package com.azuracoder.dao;

import java.sql.*;
import com.azuracoder.model.Note;

/**
 *
 * @author RaulIqbal
 */
public class NoteDAO {

    private static final String INSERT_NOTE = "INSERT INTO notes (title, content) VALUES (?,?,?)";
    private static final String SELECT_ALL = "SELECT * FROM notes";

    public void insertUser(Note note) {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(INSERT_NOTE)) {
            ps.setString(1, note.getTitle());
            ps.setString(2, note.getContent());
            
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
