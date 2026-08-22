package src.com.adse2509.sess11_additional_java_features;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Java program to demonstrate all the major stream operations.
 *
 * @author Machuki
 */
public class CombinedStreamDemo
{
    //=============================================
    // Simple Student Class
    //=============================================
    static class Student
    {
        private String name;
        private int age;
        private List<Integer> grades;

        public Student(String name, int age, List<Integer> grades)
        {
            this.name = name;
            this.age = age;
            this.grades = grades;
        }

        public String getName()
        {
            return name;
        }

        public int getAge()
        {
            return age;
        }

        public List<Integer> getGrades()
        {
            return grades;
        }

        @Override
        public String toString()
        {
            return "Student{" +
                    "name ='" + name + '\'' +
                    ", age = " + age +
                    ", grades = " + grades +
                    '}';
        }
    }

    //=============================================
    // Simple Employee Class
    //=============================================
    static  class Employee
    {
        private String name;
        private String department;
        private double salary;

        public Employee(String name, String department, double salary)
        {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public String getName()
        {
            return name;
        }

        public String getDepartment()
        {
            return department;
        }

        public double getSalary()
        {
            return salary;
        }

        @Override
        public String toString()
        {
            return "Employee{" +
                    "name = '" + name + '\'' +
                    ", department = '" + department + '\'' +
                    ", salary = " + salary +
                    '}';
        }
    }

    // main method begins program execution
    public static void main(String[] args)
    {
        // ==========================================
        // 1. Create dummy student and employee data
        // ==========================================

        List<Student> students = Arrays.asList(
                new Student("Jane Kamau", 20, Arrays.asList(78,85,90)),
                new Student("Job Mutisya", 22, Arrays.asList(88,92,79)),
                new Student("Cate Karanja", 19, Arrays.asList(95,90,100)),
                new Student("Diana Chelang'at", 20, Arrays.asList(55,60,65))
        );

        List<Employee> employees = Arrays.asList(
                new Employee("Fatma Ayan","HR",65000),
                new Employee("Elias Kimani","IT",80000),
                new Employee("Ian Jones","Finance",85000),
                new Employee("George Ndung'u","IT",90000),
                new Employee("Hilda Wamaitha","Finance",75000)
        );

        //=============================================
        // 2. map(): Convert student names to uppercase
        //=============================================
        List<String> uppercaseStudentName = students.stream()
                .map(s -> s.getName().toUpperCase()).toList();
        System.out.println("Using map() to convert student names to upper case.");
        System.out.println(uppercaseStudentName);

        //=============================================
        // 3. sorted(): Stort students by age ascending
        //=============================================
        List<Student> sortedByAge = students.stream()
                .sorted(Comparator.comparing(Student::getAge)).toList();
        System.out.println("\nUsing sorted() to arrange students by age (ascending).");
        sortedByAge.forEach(System.out::println);

        //=============================================
        // 4. filter(): filter students with a mean grade > 80
        //=============================================
        List<Student> meanAbove80 = students.stream()
                .filter(s -> s.getGrades().stream().mapToInt(n -> n)
                        .average().orElse(0)>80).toList();
        System.out.println("\nUsing filter() to get students with a mean grade above 80.");
        meanAbove80.forEach(System.out::println);
        //=============================================
        // 5. flatMap(): put(flatten) all grades into one list
        //=============================================
        List<Integer> allGrades = students.stream()
                .flatMap(s -> s.getGrades().stream()).toList();
        System.out.println("\nUsing map's flatMap() to merge all grades into a single list.");
        System.out.println(allGrades);

        //=============================================
        // 6. reduce(): use reduce to ge the sum of all grades
        //=============================================
        // int classTotal = allGrades.stream().mapToInt(n -> n).sum();
        int classTotal = allGrades.stream().reduce(0, Integer::sum);
        System.out.println("\nreduce - Sum of all student grades is: " + classTotal);

        // ====================================================
        // 7. collect(): use collect to convert employee names to a set
        // ====================================================
        Set<String> employeeNames = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toSet());

        System.out.println("\nUse collect() to get a set of employee names");
        System.out.println(employeeNames);

        // ====================================================
        // 8. groupingBy(): Group employees by department
        // ====================================================
        Map<String,List<Employee>> groupedByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        System.out.println("\nUse groupBy() to group employees by department");
        groupedByDept.forEach((dept,empList) -> {
            System.out.println(dept + ": " + empList);
        });
    }
}