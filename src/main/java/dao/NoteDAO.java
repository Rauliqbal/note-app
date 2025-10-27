package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Note;

/**
 *
 * @author RaulIqbal
 */
public class NoteDAO {

    // Create
    public void insert(Note note) {
        String sql = "INSERT INTO notes (title, content) VALUES (?,?)";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, note.getTitle());
            ps.setString(2, note.getContent());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get All
    public List<Note> getAll() {
        String sql = "SELECT * FROM notes ORDER BY id DESC";
        List<Note> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Note(rs.getInt("id"), rs.getString("title"), rs.getString("content")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public Note get(int id) {
        String sql = "SELECT * FROM notes WHERE id=?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Note(rs.getInt("id"), rs.getString("title"), rs.getString("content"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
//    Update 
    public void update(Note note){
        String sql = "UPDATE notes SET title=?, content=? WHERE id=?";
        
        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, note.getTitle());
            stmt.setString(2, note.getContent());
            stmt.setInt(3, note.getId());
            
            stmt.executeUpdate();
            
        } catch (Exception e) {
            e.printStackTrace(); 
        }
    }
}
