package Assignment4;
import java.sql.SQLOutput;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class Employee {
    int id;
    String name;
    String dept;
    int salary;
    List<String> skills;

    Employee(int id, String name, String dept, int salary, List<String> skills) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.skills = skills;
    }

    @Override
    public String toString() {
        return name + " | " + dept + " | " + salary;
    }
}


public class Assignmentfour {
    static void main() {
        System.out.println("---Assignment 4---");
        List<Employee> employees = List.of(
                new Employee(1, "Aman", "IT", 70000, List.of("Java", "Spring")),
                new Employee(2, "Ravi", "HR", 40000, List.of("Recruitment")),
                new Employee(3, "Neha", "IT", 90000, List.of("Java", "Docker")),
                new Employee(4, "Pooja", "Finance", 60000, List.of("Excel", "Accounts")),
                new Employee(5, "Aman", "IT", 70000, List.of("Java", "Spring"))
        );


//        System.out.println(employees);

        System.out.println("----Employee those salary Greater then 600000----");
        List<Employee> ob1 = employees.stream()
                .filter(emp -> emp.salary > 60000)
                .collect(Collectors.toList());

        System.out.println(ob1);


        //Maped only employee names
        List<String> obj2=employees.stream().map(e -> e.name).collect(Collectors.toList());
        System.out.println("----Maped Employee Name----");
        System.out.println(obj2);

        //Finding all unique employee names
        System.out.println("----All Unique Employee Name----");
        Set<String> obj3=employees.stream().map(e -> e.name).collect(Collectors.toSet());

        System.out.println(obj3);

        //Sorted by Salary
        System.out.println("----Employee sorted by its salary in Desending order----");
        List<Employee> obj4= employees.stream().sorted(Comparator.comparingInt((Employee e) -> e.salary).reversed()).collect(Collectors.toList());
        System.out.println(obj4);

        //Finding 2nd & 3rd highest paid employee
        System.out.println("----2nd & 3rd Heihest paid employee----");
        List<Employee> obj5 = employees.stream().sorted(Comparator.comparingInt((Employee e) -> e.salary).reversed()).skip(1).limit(2).collect(Collectors.toList());
        System.out.println(obj5);

        //flatMap

        System.out.println("----ALL Unique skills acoross Employee----");
        Set<String> obj6 = employees.stream().flatMap(e -> e.skills.stream()).collect(Collectors.toSet());
        System.out.println(obj6);


        //Using reduce calculaing total salary
        System.out.println("----Total Salary----");
        int totalSal = employees.stream().map(e -> e.salary).reduce(0, Integer :: sum);
        System.out.println(totalSal);

        //Calculating Avg Sal of employee

        System.out.println("----Avg Employee Sal----");
        double avgSal = employees.stream().map(e -> e.salary).reduce(0, Integer::sum)/(double) employees.stream().count();
        System.out.println(avgSal);

        //Grouping emp by dept.

        System.out.println("----Grouping Employee by Department----");
        Map<String, List<Employee>> obj7= employees.stream().collect(Collectors.groupingBy(e -> e.dept));
        System.out.println(obj7);

        //Find highest paid employee in each department
        System.out.println("----Highest paid employee in each department----");
        Map<String, Employee> obj10 = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingInt(e -> e.salary)),
                                Optional::get
                        )
                ));

        System.out.println(obj10);

        //Creating a single stream pipeline
        System.out.println("----Top Skilled High Earners----");
        List<String> obj11 = employees.stream()
                .filter(e -> e.dept.equals("IT"))
                .filter(e -> e.salary > 60000)
                .flatMap(e -> e.skills.stream())
                .distinct()
                .sorted()
                .limit(3)
                .collect(Collectors.toList());
        System.out.println(obj11);

        // Department Salary Report

        System.out.println("---- Department Salary Report ----");
        Map<String, Map<String, Double>> deptReport = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.collectingAndThen(Collectors.toList(), list -> {
                            double total = list.stream()
                                    .map(emp -> emp.salary)
                                    .reduce(0, Integer::sum);

                            double count = list.stream().count();

                            double avg = total / count;

                            return Map.of(
                                    "total", total,
                                    "average", avg,
                                    "count", count
                            );
                        })
                ));
        System.out.println(deptReport);































    }
}
