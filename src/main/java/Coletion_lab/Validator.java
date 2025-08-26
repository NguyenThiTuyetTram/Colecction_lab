package Coletion_lab;

import java.util.ArrayList;

public class Validator {


    public boolean validateCode(String code) {
        if (code == null) return false;
        return code.matches("^RA\\d{3}$");
    }


    public boolean isDuplicatedCode(String code, ArrayList<Course> courses) {
        if (code == null) return false;
        for (Course c : courses) {
            if (code.equalsIgnoreCase(c.getCode())) return true;
        }
        return false;
    }


    public boolean validateStatus(String statusStr) {
        if (statusStr == null) return false;
        String s = statusStr.trim().toLowerCase();
        return s.equals("true") || s.equals("false");
    }


    public boolean validateStatus(boolean status) {
        return true; // boolean only true/false, so considered valid
    }


    public boolean validateFlag(String flag) {
        if (flag == null) return false;
        String f = flag.trim().toLowerCase();
        return f.equals("optional") || f.equals("prerequisite") || f.equals("n/a");
    }

 
    public boolean validateDuration(short duration) {
        return duration > 0;
    }
}
