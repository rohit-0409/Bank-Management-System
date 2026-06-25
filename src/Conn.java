import javax.swing.plaf.nimbus.State;
import java.sql.*;

public class Conn {

    Connection c;
    Statement s;
    Conn(){
        try {
            c = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem","root","xEa2Y5Esbrg@");
            s = c.createStatement();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
