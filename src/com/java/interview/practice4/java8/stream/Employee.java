package com.java.interview.practice4.java8.stream;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Employee {

    private int id;
    private String name;
    private double salary;
    private String department;
    private String address;

    public Employee(int id, String name, double salary, String department, String address) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    public static void main(String[] args) {

        ArrayList<Employee> empList = new ArrayList<>();
        empList.add(new Employee(103, "Ravishankar Kumar", 45000.50, "IT", "Delhi"));
        empList.add(new Employee(105, "Priya Sharma", 52000.75, "HR", "Mumbai"));
        empList.add(new Employee(101, "Amit Verma", 48000.00, "Finance", "Pune"));
        empList.add(new Employee(106, "Neha Gupta", 51000.25, "Marketing", "Bangalore"));
        empList.add(new Employee(105, "Suresh Singh", 60000.00, "Operations", "Kolkata"));
        empList.add(new Employee(102, "Suresh Singh", 60000.00, "Operations", "Kolkata"));
        empList.add(new Employee(104, "Anjali Mehta", 47000.80, "Sales", "Chennai"));

        System.out.println("Find Employee with Highest Salary");
        Employee firstMaxSalary = empList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(0).findFirst().orElse(null);
        System.out.println(firstMaxSalary);

        System.out.println("Group Employees by Department");
        Map<String, List<Employee>> empGrpByDpt = empList.stream().collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(empGrpByDpt);

        System.out.println("Count Employees by Department");
        Map<String, Long> countByDpt = empList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println(countByDpt);

        System.out.println("Sort Employees by Salary");
        empList.stream().sorted(Comparator.comparing(Employee::getSalary)).forEach(System.out::println);

        System.out.println("Find Employees salary>?");
        empList.stream().filter(e->e.getSalary()>50000).forEach(System.out::println);

        System.out.println("Count total Employees ");
        Long totalEmp = empList.stream().count();
        System.out.println(totalEmp);

        System.out.println("employee Name SortedBySalary then Name");
        empList.stream().sorted(Comparator.comparing(Employee::getSalary).thenComparing(Employee::getName)).forEach(System.out::println);

        System.out.println("=====all sorted id only=======");
        empList.stream().map(Employee::getId).sorted().forEach(System.out::println);

        System.out.println("========employee with longest name record==========");
        empList.stream().max(Comparator.comparing(e->e.getName().length())).ifPresent(System.out::println);

        System.out.println("========sum of all employee salary==========");
        double sumOfEmpSalary = empList.stream().mapToDouble(Employee::getSalary).sum();
        System.out.println(sumOfEmpSalary);

        System.out.println("========average salary ==========");
        Double avgSalary = empList.stream().collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println(avgSalary);

        System.out.println("========count employee salary > 50k==========");
        long countSalary = empList.stream().filter(e -> e.getSalary() > 50000).count();
        System.out.println(countSalary);

        System.out.println("========convert salary list to sorted unique list==========");
        empList.stream().sorted(Comparator.comparing(Employee::getSalary)).distinct().forEach(System.out::println);

        System.out.println("========convert salary list only to sorted unique list==========");
        empList.stream().map(Employee::getSalary).sorted().distinct().forEach(System.out::println);

    }
}
