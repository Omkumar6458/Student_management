package Factory;

import Dao1.StudentDao;  
import Dao1.StudentDaoImp; //

public class StudentDaoFactory {
    private static StudentDao studentdao;

    static {
        studentdao = new StudentDaoImp();
    }

    public static StudentDao getStudentDAO() {
        return studentdao;
    }
}
