
public class Student {

    String name;
    String registerNumber;
    String department;
    int semester;
    int[] marks;

    String[] subjects = {
        "Java",
        "Mathematics",
        "English",
        "Data Structures",
        "Digital Electronics"
    };

    public Student(String name, String registerNumber,
                   String department, int semester, int[] marks) {

        this.name = name;
        this.registerNumber = registerNumber;
        this.department = department;
        this.semester = semester;
        this.marks = marks;
    }

    public int getTotal() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    public double getAverage() {
        return getTotal() / 5.0;
    }

    public boolean isPassed() {
        for (int mark : marks) {
            if (mark < 40) {
                return false;
            }
        }

        return true;
    }

    public String getGrade() {
        if (!isPassed()) return "F";

        double average = getAverage();

        if (average >= 90) return "A";
        if (average >= 80) return "B";
        if (average >= 70) return "C";
        if (average >= 60) return "D";
        if (average >= 50) return "E";

        return "F";
    }
}
