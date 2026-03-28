package service;


import entity.Student;
import mapper.StudentMapper;

/**
 * 业务逻辑层实现类：实现具体业务逻辑，依赖Mapper层进行数据操作
 * 职责：处理数据校验、业务规则，调用Mapper层方法完成数据操作
 */
public class StudentServiceImpl implements StudentService {

    // 依赖Mapper层（通过构造方法注入，解耦且便于测试）
    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    @Override
    public String addStudent(Student student) {
        // 1. 校验必填字段
        if (student.getStudentId() == null || student.getStudentId().trim().isEmpty()) {
            return "新增失败：学号不能为空！";
        }
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            return "新增失败：姓名不能为空！";
        }

        // 2. 校验性别合法性
        if (!"男".equals(student.getGender()) && !"女".equals(student.getGender())) {
            return "新增失败：性别必须为'男'或'女'！";
        }

        // 3. 校验年龄范围
        if (student.getAge() < 18 || student.getAge() > 25) {
            return "新增失败：年龄必须在18-25岁之间！";
        }

        // 4. 调用Mapper层新增，返回结果
        boolean isSuccess = studentMapper.add(student);
        return isSuccess ? "新增成功！" : "新增失败：学号已存在！";
    }

    @Override
    public String getStudentByStudentId(String studentId) {
        // 1. 校验学号不能为空
        if (studentId == null || studentId.trim().isEmpty()) {
            return "查询失败：学号不能为空！";
        }
        
        // 2. 调用 Mapper 层查询学生
        Student student = studentMapper.findById(studentId);
        
        // 3. 判断学生是否存在并返回结果
        if (student == null) {
            return "该学生不存在！";
        }
        return student.toString();
    }

    @Override
    public String getStudentsByClassName(String className) {
        // 1. 校验班级名称不能为空
        if (className == null || className.trim().isEmpty()) {
            return "查询失败：班级名称不能为空！";
        }
        
        // 2. 调用 Mapper 层按班级查询学生
        java.util.List<Student> students = studentMapper.findByClassName(className);
        
        // 3. 判断是否有该班级的学生并返回结果
        if (students.isEmpty()) {
            return "该班级没有学生！";
        }
        
        // 4. 拼接所有学生信息
        StringBuilder result = new StringBuilder("【" + className + "】共有" + students.size() + "名学生：\n");
        for (Student student : students) {
            result.append(student.toString()).append("\n");
        }
        return result.toString();
    }

    @Override
    public String getAllStudents() {
        // 1. 调用 Mapper 层查询所有学生
        java.util.List<Student> students = studentMapper.findAll();
        
        // 2. 判断是否有学生数据
        if (students.isEmpty()) {
            return "暂无学生数据！";
        }
        
        // 3. 拼接所有学生信息
        StringBuilder result = new StringBuilder("共有" + students.size() + "名学生：\n");
        for (Student student : students) {
            result.append(student.toString()).append("\n");
        }
        return result.toString();
    }

    @Override
    public String updateStudent(Student student) {
        // 1. 校验学号不能为空（学号是修改的依据）
        if (student.getStudentId() == null || student.getStudentId().trim().isEmpty()) {
            return "修改失败：学号不能为空！";
        }
        
        // 2. 先查询该学生是否存在
        Student existingStudent = studentMapper.findById(student.getStudentId());
        if (existingStudent == null) {
            return "修改失败：该学生不存在！";
        }
        
        // 3. 如果姓名不为空则更新姓名
        if (student.getName() != null && !student.getName().trim().isEmpty()) {
            existingStudent.setName(student.getName());
        }
        
        // 4. 如果性别不为空则更新性别，并校验合法性
        if (student.getGender() != null && !student.getGender().trim().isEmpty()) {
            if (!"男".equals(student.getGender()) && !"女".equals(student.getGender())) {
                return "修改失败：性别必须为'男'或'女'！";
            }
            existingStudent.setGender(student.getGender());
        }
        
        // 5. 如果年龄不为空则更新年龄，并校验范围
        if (student.getAge() != 0) { // 默认 int 值为 0，如果不为 0 说明设置了
            if (student.getAge() < 18 || student.getAge() > 25) {
                return "修改失败：年龄必须在 18-25 岁之间！";
            }
            existingStudent.setAge(student.getAge());
        }
        
        // 6. 如果班级不为空则更新班级
        if (student.getClassName() != null && !student.getClassName().trim().isEmpty()) {
            existingStudent.setClassName(student.getClassName());
        }
        
        // 7. 如果专业不为空则更新专业
        if (student.getMajor() != null && !student.getMajor().trim().isEmpty()) {
            existingStudent.setMajor(student.getMajor());
        }
        
        // 8. 调用 Mapper 层更新，返回结果
        boolean isSuccess = studentMapper.update(existingStudent);
        return isSuccess ? "修改成功！" : "修改失败！";
    }

    @Override
    public String deleteStudent(String studentId) {
        // 1. 校验学号不能为空
        if (studentId == null || studentId.trim().isEmpty()) {
            return "删除失败：学号不能为空！";
        }
        
        // 2. 先查询该学生是否存在
        Student student = studentMapper.findById(studentId);
        if (student == null) {
            return "删除失败：该学生不存在！";
        }
        
        // 3. 调用 Mapper 层删除，返回结果
        boolean isSuccess = studentMapper.delete(studentId);
        return isSuccess ? "删除成功！" : "删除失败！";
    }
}