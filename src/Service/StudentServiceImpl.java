
package Service;

import DTO1.Student1;
import Factory.StudentDaoFactory;
import DTO1.Student1;

public class StudentServiceImpl implements StudentService {

    @Override
    public String addStudent(Student1 student) {
        StudentDao studentDao = StudentDaoFactory.getStudentDAO();
        String status = studentDao.add(student);

        return status;
    }

    @Override
    public Student1 searchStudent(String sid) { 
        return null;
    }

    @Override
    public String updateStudent(Student1 student) {
        return null;
    }

    @Override
    public String deleteStudent(String sid) {
        return null;
    }
}

