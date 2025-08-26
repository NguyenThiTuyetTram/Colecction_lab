package Coletion_lab;

import java.util.ArrayList;
import java.util.Scanner;

public class CourseManagement {

    private ArrayList<Course> courses;

    public CourseManagement() {
        courses = new ArrayList<>();
    }


    private void input(Scanner sc) {
        Course c = new Course();
        c.input(sc, courses);
        courses.add(c);
        System.out.println("Course add successfully");
    }


    private void search(Scanner sc) {
        System.out.println("\nSearch by attribute:");
        System.out.println("1. Code");
        System.out.println("2. Name");
        System.out.println("3. Status");
        System.out.println("4. Duration");
        System.out.println("5. Flag");
        System.out.print("Enter your choice (1-5): ");
        String opt = sc.nextLine().trim();

        ArrayList<Course> result = new ArrayList<>();

        switch (opt) {
            case "1":
                System.out.print("Enter code: ");
                String code = sc.nextLine().trim();
                for (Course c : courses) {
                    if (c.getCode().equalsIgnoreCase(code)) result.add(c);
                }
                break;

            case "2":
                System.out.print("Enter name (full or part): ");
                String name = sc.nextLine().trim().toLowerCase();
                for (Course c : courses) {
                    if (c.getName().toLowerCase().contains(name)) result.add(c);
                }
                break;

            case "3":
                System.out.print("Enter status (0 = active, 1 = inactive): ");
                String statusInput = sc.nextLine().trim();
                boolean status = statusInput.equals("0"); // 0: true, ...
                for (Course c : courses) {
                    if (c.isStatus() == status) result.add(c);
                }
                break;

            case "4":
                System.out.print("Enter duration: ");
                short duration = Short.parseShort(sc.nextLine().trim());
                for (Course c : courses) {
                    if (c.getDuration() == duration) result.add(c);
                }
                break;

            case "5":
                System.out.println("Choose flag:");
                System.out.println("1. optional");
                System.out.println("2. prerequisite");
                System.out.println("3. N/A");
                String fopt = sc.nextLine().trim();
                String flag = null;
                if (fopt.equals("1")) flag = "optional";
                else if (fopt.equals("2")) {
                    flag = "prerequisite";
                } else if (fopt.equals("3")) {
                    flag = "N/A";
                }


                if (flag != null) {
                    for (Course c : courses) {
                        if (c.getFlag().equalsIgnoreCase(flag)) result.add(c);
                    }
                }
                break;

            default:
                System.out.println("Invalid choice");
        }

        if (result.isEmpty()) {
            System.out.println("No match courses found");
        } else {
            System.out.println("Found " + result.size() + " course(s):");
            for (Course c : result) System.out.println(c);
        }
    }


    private void displayAll(Scanner sc) {
        System.out.println("\nDisplay courses by flag:");
        System.out.println("1. optional");
        System.out.println("2. prerequisite");
        System.out.println("3. N/A");
        System.out.println("4. All");
        System.out.print("Enter your choice (1-4): ");
        String opt = sc.nextLine().trim();

        String flag = null;
        switch (opt) {
            case "1":
                flag = "optional";
                break;
            case "2":
                flag = "prerequisite";
                break;
            case "3":
                flag = "N/A";
                break;
            case "4":
                flag = "all";
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        if (flag.equals("all")) {
            if (courses.isEmpty()) {
                System.out.println("No courses to show");
            } else {
                for (Course c : courses) System.out.println(c);
            }
        } else {
            boolean found = false;
            for (Course c : courses) {
                if (c.getFlag().equalsIgnoreCase(flag)) {
                    System.out.println(c);
                    found = true;
                }
            }
            if (!found) System.out.println("No courses with flag: " + flag);
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseManagement manager = new CourseManagement();
        String choice;


        menuLoop:
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Create a course and input data");
            System.out.println("2. Search courses by attribute");
            System.out.println("3. Display all courses by flag");
            System.out.println("4. Quit");
            System.out.print("Enter choice (1-4): ");
            choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    manager.input(sc);
                    break;
                case "2":
                    manager.search(sc);
                    break;
                case "3":
                    manager.displayAll(sc);
                    break;
                case "4":
                    System.out.println("Exit program");
                    break menuLoop;
                default:
                    System.out.println("Invalid choice. Please enter 1-4 again");
            }
        }
        sc.close();
    }
}
