package mapper;

import entity.Student;
import java.util.List;

/**
 * 数据访问层接口：定义学生数据的CRUD操作规范
 * 职责：仅声明数据操作方法，不涉及业务逻辑和实现
 */
public interface StudentMapper {

    /**
     * 新增学生
     * @param student 学生对象（包含学号等信息）
     * @return 新增成功返回 true，失败返回 false（如学号已存在时返回 false）
     */
    boolean add(Student student);
    
    /**
     * 按学号查询学生
     * @param studentId 学号
     * @return 学生对象，若不存在则返回 null
     */
    Student findById(String studentId);
    
    /**
     * 按班级查询学生列表
     * @param className 班级名称
     * @return 该班级的所有学生列表
     */
    List<Student> findByClassName(String className);
    
    /**
     * 查询所有学生
     * @return 所有学生列表
     */
    List<Student> findAll();
    
    /**
     * 更新学生信息
     * @param student 包含更新信息的学生对象
     * @return 更新成功返回 true，失败返回 false（如学号不存在时返回 false）
     */
    boolean update(Student student);
    
    /**
     * 按学号删除学生
     * @param studentId 学号
     * @return 删除成功返回 true，失败返回 false（如学号不存在时返回 false）
     */
    boolean delete(String studentId);

}