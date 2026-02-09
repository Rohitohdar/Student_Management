
import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertStudent {

    public static void main(String[] args) {
        try {
            Connection con = MainConnection.getConnection();

            String sql = "INSERT INTO student VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 1);
            ps.setString(2, "Rohit");
            ps.setInt(3, 20);
            ps.setString(4, "BTech");

            ps.executeUpdate();
            System.out.println("Student inserted successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

