package org.streamspractice;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.lang.Math.max;

public class Main {

    public static void main(String[] args) {
        Employee emp1 = new Employee("Alice", 30, 50000, "HR");
        Employee emp2 = new Employee("Bob", 25, 60000, "IT");
        Employee emp3 = new Employee("Charlie", 35, 55000, "Finance");
        Employee emp4 = new Employee("David", 28, 45000, "IT");
        Employee emp5 = new Employee("Eve", 32, 70000, "HR");

//        IT -> Bob, David > 2 employees then return the department name



        List<Employee> employees = Arrays.asList(emp1, emp2, emp3, emp4, emp5);

        //sort employee based on salary
      List<Employee>  sortedEmployees =  employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))  //use reverseOrder() for descending order
                .collect(Collectors.toList());
        System.out.println(sortedEmployees);

        //Calculate average salary
       double avgSalary =  employees
                .stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        System.out.println("Average Salary: " + avgSalary);

        //Partition employees based on age being even or odd
        Map<Boolean, List<Employee>> collect = employees.stream()
                .collect(Collectors.partitioningBy(emp -> emp.getAge() % 2 == 0));
        System.out.println(collect);

        //group employees based on the length of their name
        Map<Integer, List<Employee>> collect1 = employees.stream()
                .collect(Collectors.groupingBy(emp -> emp.getName().length()));

        System.out.println(collect1);

        List<String> fruits = Arrays.asList("apple", "banana", "orange", "grape", "kiwi", "orange" , "banana");

        //Count the occurrences of each fruit
        Map<String, Long> collect2 = fruits.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(collect2);

        //Calculate the average salary for each department
        Map<String, Double> collect3 = employees
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble((Employee::getSalary))));
        System.out.println(collect3);

        //Find the employee with the highest salary in each department
        Map<String, Optional<Employee>> collect4 = employees
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
        System.out.println(collect4);

        //List of employees in each department where the number of employees in that department is greater than or equal to 2
        List<Map.Entry<String, List<Employee>>> collect5 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.toList()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue().size() >= 2)
                .collect(Collectors.toList());

        System.out.println(collect5);

    Sjas


    }
}
