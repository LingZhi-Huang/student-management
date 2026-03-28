package mapper;

import entity.Student;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据访问层实现类：用HashMap模拟数据库，实现StudentMapper接口的方法
 * 职责：仅处理数据存储和读取，不做任何业务校验（校验交给Service层）
 */
public class StudentMapperImpl implements StudentMapper {

    // 用HashMap存储学生数据：key=学号（唯一），value=学生对象
    private final Map<String, Student> studentMap = new HashMap<>();

    @Override
    public boolean add(Student student) {
        // 若学号已存在，新增失败（返回 false）；否则存入 map（返回 true）
        String studentId = student.getStudentId();
        if (studentMap.containsKey(studentId)) {
            return false;
        }
        studentMap.put(studentId, student);
        return true;
    }
    
    @Override
    public Student findById(String studentId) {
        // 根据学号从 map 中获取学生对象
        return studentMap.get(studentId);
    }
    
    @Override
    public List<Student> findByClassName(String className) {
        // 遍历 map，筛选出指定班级的所有学生
        List<Student> result = new ArrayList<>();
        for (Student student : studentMap.values()) {
            if (className.equals(student.getClassName())) {
                result.add(student);
            }
        }
        return result;
    }
    
    @Override
    public List<Student> findAll() {
        // 返回 map 中的所有学生
        return new ArrayList<>(studentMap.values());
    }
    
    @Override
    public boolean update(Student student) {
        // 若学号不存在，更新失败（返回 false）；否则更新 map 中的数据（返回 true）
        String studentId = student.getStudentId();
        if (!studentMap.containsKey(studentId)) {
            return false;
        }
        studentMap.put(studentId, student);
        return true;
    }
    
    @Override
    public boolean delete(String studentId) {
        // 若学号不存在，删除失败（返回 false）；否则从 map 中移除（返回 true）
        if (!studentMap.containsKey(studentId)) {
            return false;
        }
        studentMap.remove(studentId);
        return true;
    }


}