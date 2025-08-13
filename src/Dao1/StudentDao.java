package Dao1;

import DTO1.Student1;

public interface StudentDao {
      public String add(Student1 student);

      public Student1 search( String sid);
      
      public String update(Student1 student);

      public String delete( String sid);

}

