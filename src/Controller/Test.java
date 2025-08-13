package Controller;
import DTO1.Student1;
import Factory.StudentServiceFactory;
import Service.StudentService;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Test {
public static void main(String[] args) {
  BufferedReader br = null;

System.out.println("Student management system ");

  try {
      br = new BufferedReader(new InputStreamReader(System.in));

      String id = "";
      String name = "";
      String regNo = "";
      String status ="";
      Student1 student = null;

  StudentService studentservice = StudentServiceFactory.getStudentService();
      while (true) { 
          System.out.println("1 .Add ");
          System.out.println("2 Search ");
           System.out.println("3  update");
            System.out.println("4 Delete ");
             System.out.println("5  exit ");
             System.out.println("option   : : ");

             int option = Integer.parseInt(br.readLine());

             switch(option){
              case 1:
                     System.out.println("Student id ");
                     id = br.readLine();
                     System.out.println("student name");
                     name = br.readLine();
                     System.out.println("Student RegNo");
                     regNo = br.readLine();
                     status = studentservice.addStudent(student);
                     if(status.equalsIgnoreCase("success"))
                     {
                      System.out.println("status  : Student added");
                     }

                     if(status.equalsIgnoreCase("existed"))
                     {
                      System.out.println("status : already present ");
                     }
                    break;
              case 2:
                    System.out.println("search module ");
                    break;
              case 3:
                    System.out.println(" update module ");
                    break;

             case 4:
                    System.out.println("delete module ");
                    break;
            case 5:
                    System.out.println("exit module ");
                    return;        
            default :
               System.out.println("enter valid ");
               break;



             }

      }

  } catch (Exception e) {
  }
  


}
}
