package Myproject;

import java.util.Scanner;
import Myproject.Student;
import Myproject.StudentService1;

public class TestStudentMgnt {

    public static void main(String[] args) {
        int choice = 0;
        Scanner sc = new Scanner(System.in);
        
        do {
            System.out.println("\n1. Add new student\n2. Delete by id\n3. Update by id\n4. Display all");
            System.out.println("5. Display by id\n6. Display by name\n7. Exit\nChoice:");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    boolean status = StudentService1.addNewStudent();
                    if (status) {
                        System.out.println("Student added successfully");
                    } else {
                        System.out.println("Student not added");
                    }
                    break;

                case 2:
                    System.out.println("Enter id to delete");
                    int idDel = sc.nextInt();
                    int flag = StudentService1.deleteById(idDel);
                    if (flag == 1) {
                        System.out.println("Found and deleted successfully");
                    } else if (flag == 2) {
                        System.out.println("Found and not deleted successfully");
                    } else {
                        System.out.println("not found");
                    }
                    break;

                case 3:
                    System.out.println("Enter id to update data");
                    int idUpd = sc.nextInt();
                    System.out.println("Enter new m1");
                    float nm1 = sc.nextFloat();
                    System.out.println("Enter new m2");
                    float nm2 = sc.nextFloat();
                    System.out.println("Enter new m3");
                    float nm3 = sc.nextFloat();
                    boolean upStatus = StudentService1.updateById(idUpd, nm1, nm2, nm3);
                    if (upStatus) {
                        System.out.println("updation done");
                    } else {
                        System.out.println("not found");
                    }
                    break;

                case 4:
                    Student[] allArr = StudentService1.displayAll();
                    for (Student s : allArr) {
                        if (s != null) {
                            System.out.println(s);
                        } else {
                            break;
                        }
                    }
                    break;

                case 5:
                    System.out.println("Enter id to search");
                    int idSearch = sc.nextInt();
                    Student sFound = StudentService1.findById(idSearch);
                    if (sFound != null) {
                        System.out.println(sFound);
                    } else {
                        System.out.println("not found");
                    }
                    break;

                case 6:
                    System.out.println("Enter name to search");
                    String nmSearch = sc.next();
                    Student[] nameArr = StudentService1.findByName(nmSearch);
                    if (nameArr != null) {
                        for (Student s : nameArr) {
                            if (s != null) {
                                System.out.println(s);
                            }
                        }
                    } else {
                        System.out.println("not found");
                    }
                    break;

                case 7:
                    System.out.println("thank you for visiting...........");
                    break;

                default:
                    System.out.println("Wrong choice");
            }
        } while (choice != 7);
        
        sc.close();
    }
}
