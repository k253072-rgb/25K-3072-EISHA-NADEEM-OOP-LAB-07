package LabTask07;
class Course{
    void calculateGrade(int assignments, int exams){
        System.out.println("Course grade Calculator");
    }
}
class ProgrammingCourse extends Course{
    void calculateGrade(int assignments, int exams){
        double grade = (assignments * 0.3) + (exams * 0.7);
        System.out.println("Programming course grade: " + grade);
    }
}
class MathematicsCourse extends Course{
    void calculateGrade(int assignments, int exams){
        double grade = (assignments * 0.4) + (exams * 0.6);
        System.out.println("Mathematics course grade: " + grade);
    }
}
class DesignCourse extends Course{
    void calculateGrade(int assignments, int exams){
        double grade = (assignments * 0.5) + (exams * 0.5);
        System.out.println("Design course grade: " + grade);
    }
}
public class LearningPlatform {
    public static void main(String[] args){
        Course c1 = new ProgrammingCourse();
        c1.calculateGrade(92, 90);
        Course c2 = new MathematicsCourse();
        c2.calculateGrade(96, 92);
        Course c3 = new DesignCourse();
        c3.calculateGrade(91, 94);
    }
}
