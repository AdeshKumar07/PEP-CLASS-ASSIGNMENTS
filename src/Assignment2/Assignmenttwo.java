package Assignment2;

abstract class Student {
    static String universityName;
    private int rollNumber;
    private String name;
    private int semester;
    final int MAX_SEMESTER = 8;

    static {
        universityName = "Lovely professional University";
    }

    Student(int rollNumber, String name, int semester) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.semester = semester;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        if (semester < 0 || semester>8) {
            System.out.println("Invalid Semester");
        } else {
            this.semester = semester;
        }
    }

    void displayUniversityName() {
        System.out.println("University Name: " + universityName);
    }

    final void showRules() {
        System.out.println("Total Semester are: " + MAX_SEMESTER);
    }

    abstract void calculateGrade();
    abstract void displayDetails();
}

class EngineeringStudent extends Student {
    int internalMarks;
    int externalMarks;

    EngineeringStudent(int rollNumber, String name, int semester, int internalMarks, int externalMarks) {
        super(rollNumber, name, semester);
        this.internalMarks = internalMarks;
        this.externalMarks = externalMarks;
    }

    public void calculateGrade() {
        int totalMarks = internalMarks + externalMarks;
        System.out.println("Total Marks: " + totalMarks);
    }

    public void displayDetails() {
        System.out.println("Engineering Student: " + getName() + ", Roll: " + getRollNumber() + ", Semester: " + getSemester());
    }
}

class MedicalStudent extends Student {
    int practicalMarks;
    int theoryMarks;

    MedicalStudent(int rollNumber, String name, int semester, int practicalMarks, int theoryMarks) {
        super(rollNumber, name, semester);
        this.practicalMarks = practicalMarks;
        this.theoryMarks = theoryMarks;
    }

    public void calculateGrade() {
        int totalMarks = practicalMarks + theoryMarks;
        System.out.println("Total Marks: " + totalMarks);
    }

    public void displayDetails() {
        System.out.println("Medical Student: " + getName() + ", Roll: " + getRollNumber() + ", Semester: " + getSemester());
    }
}

interface SportParticipation {
    void playSport();
}

interface CulturalParticipation {
    void performActivity();
}


class AllRounderStudent extends Student implements SportParticipation, CulturalParticipation {

    AllRounderStudent(int rollNumber, String name, int semester) {
        super(rollNumber, name, semester);
    }

    public void calculateGrade() {
        System.out.println("Calculating Grade for All Rounder Student");
    }

    public void displayDetails() {
        System.out.println("All Rounder Student: " + getName() + ", Roll: " + getRollNumber() + ", Semester: " + getSemester());
    }

    public void playSport() {
        System.out.println("Participating in Sports");
    }

    public void performActivity() {
        System.out.println("Performing Cultural Activity");
    }
}

public class Assignmenttwo {
    public static void main(String[] args) {
        System.out.println("University Student Management System");

        Student engS = new EngineeringStudent(101, "Aman", 4, 40, 50);
        Student medS=new MedicalStudent(201,"Ravi",3,45,40);
        Student allR=new AllRounderStudent(301,"Simran",2);

        engS.calculateGrade();
        engS.setSemester(9);
        engS.displayDetails();
        medS.calculateGrade();
        medS.displayDetails();
        allR.calculateGrade();
        allR.displayDetails();
    }
}

