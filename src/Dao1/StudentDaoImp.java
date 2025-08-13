
package Dao1;
//import Dao1.StudentDao;
import DTO1.Student1;
import Factory.ConnectionFactory;

import java.sql.*;
public  class StudentDaoImp implements StudentDao{

  @Override
  public String add(Student1 student)
  {
    String status ="";
     try {
         
     } catch (Exception e) {
     }
     return status;
  }

  @Override
  public Student1 search(String sid)
  {
    Student1 student = null;
      try {

           Connection con = ConnectionFactory.getConnection();
         
           Statement st = con.createStatement();
          

            ResultSet rs = st.executeQuery("SELECT * FROM Student WHERE id = '" + sid + "'");

            boolean b = rs.next();

            if(b == true)
            {
              student = new student1();
              student.setSid(rs.getString("id"));

              student.setName(rs.getString("name"));

              student.setReg(rs.getString("regNo"));
            }


    

     

          
      } catch (Exception e) {




      }
  }


  @Override
  public String update(Student1 student)
  {
    return null;
  }

  @Override
  public String delete(String sid)
  {
    return null;
  }



}
    