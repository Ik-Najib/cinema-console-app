import java.sql.*;
public class FilmDAO {

    public void addFilm (Film film) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "insert into film (id,titre,duree,categorie) values (?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1,film.getIdFilm());
        ps.setString(2,film.getTitre());
        ps.setInt(3,film.getDuree());
        ps.setString(4, film.getCategorie());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }


    public void deleteFilm (int id) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "delet from film where id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1,id);
        ps.executeUpdate();
        ps.close();
        conn.close();
    }
}
