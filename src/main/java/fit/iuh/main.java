package fit.iuh;

import fit.iuh.entity.Clazz;
import fit.iuh.entity.Employee;
import fit.iuh.entity.Person;
import fit.iuh.entity.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class main {
    private static ApplicationContext context;
    public static void main(String[] args) {
        context = new ClassPathXmlApplicationContext("META-INF//beans.xml");
//        Student student = context.getBean("student1", Student.class);
//        Student student2 = context.getBean("student2", Student.class);
//        System.out.println(student);
//        System.out.println(student2);
//        Person person = context.getBean("person", Person.class);
//        System.out.println(person);
//        Clazz clazz = context.getBean("clazz2", Clazz.class);
//        System.out.println(clazz);
        Employee employee = context.getBean("employee", Employee.class);
        System.out.println(employee);
    }
}
