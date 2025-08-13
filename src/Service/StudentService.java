package Service;

import DTO1.Student1;

public interface StudentService {
  public String addStudent(Student1 student);

  public Student1 searchStudent(String sid);

  public String updateStudent(Student1 student);


  public String deleteStudent(String sid);
}
