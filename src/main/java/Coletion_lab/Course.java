package Coletion_lab;

import java.util.ArrayList;
import java.util.Scanner;

public class Course {
    private String code;
    private String name;
    private boolean status;
    private short duration;
    private String flag;

    public Course() {
    }

    public Course(String code, String name, boolean status, short duration, String flag) {
        this.code = code;
        this.name = name;
        this.status = status;
        this.duration = duration;
        this.flag = flag;
    }


    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public short getDuration() {
        return duration;
    }

    public void setDuration(short duration) {
        this.duration = duration;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    @Override
    public String toString() {
        return String.format("Course{code='%s', name='%s', status=%s, duration=%d, flag='%s'}",
                code, name, status, duration, flag);
    }


    public void input(Scanner sc, ArrayList<Course> courses) {
        Validator v = new Validator();
        // enter code
        while (true) {
            System.out.print("Enter code (format RAxxx): ");
            String c = sc.nextLine().trim();
            if (!v.validateCode(c)) {
                System.out.println("Invalid code. Must be RA follow by RAxxx ( x is digit )");
                continue;
            }
            if (v.isDuplicatedCode(c, courses)) {
                System.out.println("Code duplicated. Try enter code agian");
                continue;
            }
            this.code = c;
            break;
        }

        // enter name
        while (true) {
            System.out.print("Enter name: ");
            String n = sc.nextLine().trim();
            if (n.isEmpty()) {
                System.out.println("Name must not empty");
                continue;
            }
            this.name = n;
            break;
        }
        // enter status
        while (true) {
            System.out.print("Enter status (true/false): ");
            String s = sc.nextLine().trim();
            if (!v.validateStatus(s)) {
                System.out.println("Status invalid. Only 'true' or 'false'.");
                continue;
            }
            this.status = Boolean.parseBoolean(s.toLowerCase());
            break;
        }
        // enter duration
        while (true) {
            System.out.print("Enter duration (positive integer): ");
            String dstr = sc.nextLine().trim();
            try {
                int di = Integer.parseInt(dstr);
                if (di <= 0 || di > Short.MAX_VALUE) {
                    System.out.println("Duration must be > 0 and fit in short");
                    continue;
                }
                this.duration = (short) di;
                if (!v.validateDuration(this.duration)) {
                    System.out.println("Duration invalid");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Enter valid number for duration");
            }
        }

        // enter flag
        while (true) {
            System.out.print("Enter flag (optional / prerequisite / N/A): ");
            String f = sc.nextLine().trim();
            if (!v.validateFlag(f)) {
                System.out.println("Flag invalid. Only 'optional', 'prerequisite', 'N/A'");
                continue;
            }
            this.flag = f;
            break;
        }
    }
}
