package Factory;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {
  public static Connection con;

  static{
    try {
        
    Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL driver
    
    Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/Studentdata", 
        "host", 
        "Om@645800"
    );

    System.out.println("success");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public static Connection getConnection()
  {
    return con;
  }

  public static void close()
  {
     try {
          con.close();
     } catch (Exception e) {
        e.printStackTrace();
     }
  }
}
