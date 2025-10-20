import java.util.Scanner;

class Student{
    private int id;
    private String name;
    private double marks;

public Student (int id,String name,double marks) {
    this.id = id;
    this.name = name;
    this.marks = marks;
}

public int getId() {
    return id;
}

public void displayInfo(){
System.err.println("Student id :" + id);
System.out.println("Name:" + name);
System.out.println("Marks:" + marks);
}
}

public class StudentManagementSystem {
    private Student student;

    public void addStudent(int id,String name,double marks){
    student = new Student(id,name,marks);
    System.out.println("Student added successfully");
    }

    public void viewStudent(){
        if(student != null){
            System.err.println("/n Student Details:");
            student.displayInfo();
        }else{
            System.out.println("No student record found");
        }
    }

    public void removeStudent(){
        if(student != null){
        student = null;
        System.out.println("Student removed successfully");
        }else{
            System.out.println("No student record to remove");
        }
    }

    public void searchStudent(int id){
        if(student != null && student.getId() == id){
    System.out.println("/n Student found");
    student.displayInfo();
        }else{
            System.out.println("Student not found with id:" + id);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem system = new StudentManagementSystem();
        int choice;

        do{
            System.out.println("/n Student student Management System");
            System.out.println("1. Add student");
            System.out.println("2. View student");
            System.out.println("3. Search Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Exit");
            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            
        switch(choice){
            case 1:
            System.out.print("Enter Id:");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Name:");
            String name = sc.nextLine();
            System.out.print("Enter Marks:");
            double marks = sc.nextDouble();
            system.addStudent(id,name,marks);
            break;

            case 2:
            system.viewStudent();
            break;

            case 3:
            System.out.print("Enter id to search:");
            int searchId = sc.nextInt();
            system.searchStudent(searchId);
            break;

            case 4:
            system.removeStudent();
            break;

            case 5:
            System.out.println("Existing program");
            break;

            default:
            System.out.println("Invalid choice: Try Again!");

        }
        }while (choice != 5);

        sc.close();
    }
    
}
