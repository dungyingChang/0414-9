class Student {
    String name;
    int score;

    Student(String name, int score) {
        this.name = name;
        this.score = score;
    }
}

public class ying {
    public static void main(String[] args) {

        Student s = new Student("Tom", 85);

        updateScore(s, 95);

        System.out.println(s.name + ": " + s.score);
    }

    public static void updateScore(Student s, int newScore) {
        s.score = newScore;
    }
}