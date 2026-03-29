package aplication;

import entities.Employee;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args){
        Scanner t = new Scanner(System.in);
        String path = "C://temp//num.txt";


        try (BufferedReader br = new BufferedReader(new FileReader(path))){
            String line = br.readLine();
            List<Employee> list = new ArrayList<>();
            while(line!=null){
                String[] fields = line.split(",");
                list.add(new Employee(fields[0],fields[1],Double.parseDouble(fields[2])));
                line = br.readLine();
            }
            Comparator<String> comp = (Comparator.comparing(String::toUpperCase));
            System.out.print("Enter the salary: R$");
            double sal = t.nextDouble();
            List<String> emailEmployee = list.stream()
                    .filter(s -> s.getSalary() > sal)
                    .map(Employee::getEmail)
                    .sorted(comp)
                    .toList();

            double sum = list.stream()
                            .filter(x -> x.getName().startsWith("M"))
                                    .map(Employee::getSalary)
                                            .reduce(0.0, Double::sum);


            System.out.println("Email of employees whose salary is more than R$" + String.format("%.2f",sal));
            emailEmployee.forEach(System.out::println);

            System.out.println("Sum of salary of employees whose name starts with 'M' :" + String.format("%.2f",sum));
            t.close();
        }catch (IOException e){
            throw new RuntimeException();
        }

    }
}
