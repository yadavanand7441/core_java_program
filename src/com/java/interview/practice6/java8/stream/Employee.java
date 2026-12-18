package com.java.interview.practice6.java8.stream;

import java.util.*;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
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
        empList.add(new Employee(102, "Sanjay Singh", 605000.00, "Operations", "Delhi"));
        empList.add(new Employee(104, "Anjali Mehta", 47000.80, "Sales", "Chennai"));

        HashSet<Employee> employees = new HashSet<>(empList);
        System.out.println(employees);

        Map<Integer, List<Employee>> mapsData = new HashMap<>();
        for (int i = 0; i < empList.size(); i++) {
            mapsData.put(i, Arrays.asList(empList.get(i)));
        }
        System.out.println(mapsData);


        System.out.println("========count employee salary > 50k==========");
        Long countMore = empList.stream().filter(e -> e.getSalary() > 50000).count();
        System.out.println("countMore: " + countMore);

        System.out.println("========average salary ==========");
        double avgSalary = empList.stream().collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println("avgSalary: " + avgSalary);

        System.out.println("========sum of all employee salary==========");
        double sumOfSalary = empList.stream().mapToDouble(Employee::getSalary).sum();
        System.out.println("sumOfSalary: " + sumOfSalary);

        System.out.println("========employee with longest name record==========");
        empList.stream().max(Comparator.comparing(e -> e.getName().length())).ifPresent(System.out::println);

        System.out.println("=====all sorted id only=======");
        empList.stream().map(Employee::getId).sorted().forEach(System.out::println);

        System.out.println("Sort Employees by Salary");
        empList.stream().sorted(Comparator.comparing(Employee::getSalary)).forEach(System.out::println);

        System.out.println("Find Employees salary>?");
        empList.stream().filter(e -> e.getSalary() > 52000).forEach(System.out::println);

        System.out.println("Count total Employees ");
        Long totalEmp = empList.stream().collect(Collectors.counting());
        System.out.println(totalEmp);

        System.out.println("employee Name SortedBySalary then Name");
        empList.stream().sorted(Comparator.comparing(Employee::getSalary).thenComparing(Employee::getName)).forEach(System.out::println);

        System.out.println("Count Employees by Department");
        Map<String, Long> countByDpt = empList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println("empByDpt: " + countByDpt);

        System.out.println("Group Employees by Department");
        Map<String, List<Employee>> grpByDpt = empList.stream().collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println("empByDpt: " + grpByDpt);

        System.out.println("Find Employee with Highest Salary");
        Employee empMaxSalary = empList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(0).findFirst().orElse(null);
        System.out.println("empMaxSalary:" + empMaxSalary);

        System.out.println("find the maximum salary department wise");
        Map<String, Optional<Employee>> maxSalaryByDpt = empList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
        System.out.println(maxSalaryByDpt);
    }
}

