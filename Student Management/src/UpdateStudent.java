
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateStudent {

    public static void main(String[] args) {
        try {
            Connection con = MainConnection.getConnection();

            String sql = "UPDATE student SET course=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "MTech");
            ps.setInt(2, 1);

            ps.executeUpdate();
            System.out.println("Student updated successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
