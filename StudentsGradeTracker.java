import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;

public class StudentsGradeTracker extends Application {

    static ArrayList<Student> students = new ArrayList<>();

    static class Student {
        String name;
        int marks;

        Student(String n, int m) {
            this.name = n;
            this.marks = m;
        }
    }

    TextField nameField = new TextField();
    TextField marksField = new TextField();
    TextArea reportArea = new TextArea();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Students Grade Tracker");

        // Input fields
        nameField.setPromptText("Enter Name");
        marksField.setPromptText("Enter Marks");

        Button addButton = new Button("Add Student");
        addButton.setOnAction(e -> addStudent());

        Button averageButton = new Button("Calculate Average");
        averageButton.setOnAction(e -> calculateAverage());

        Button highestButton = new Button("Find Highest");
        highestButton.setOnAction(e -> findHighest());

        Button lowestButton = new Button("Find Lowest");
        lowestButton.setOnAction(e -> findLowest());

        Button reportButton = new Button("Display Report");
        reportButton.setOnAction(e -> displayReport());

        // Layout
        VBox inputBox = new VBox(10, nameField, marksField, addButton);
        HBox buttonsBox = new HBox(10, averageButton, highestButton, lowestButton, reportButton);
        VBox mainLayout = new VBox(10, inputBox, buttonsBox, reportArea);

        mainLayout.setPadding(new javafx.geometry.Insets(10));

        Scene scene = new Scene(mainLayout, 500, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Methods
    private void addStudent() {
        String name = nameField.getText();
        String marksText = marksField.getText();
        if (name.isEmpty() || marksText.isEmpty()) {
            reportArea.setText("Please enter both name and marks.");
            return;
        }
        try {
            int marks = Integer.parseInt(marksText);
            students.add(new Student(name, marks));
            reportArea.setText("Student added: " + name + " - " + marks);
            nameField.clear();
            marksField.clear();
        } catch (NumberFormatException e) {
            reportArea.setText("Please enter valid integer marks.");
        }
    }

    private void calculateAverage() {
        if (students.isEmpty()) {
            reportArea.setText("No students added yet.");
            return;
        }
        int sum = 0;
        for (Student s : students) sum += s.marks;
        double avg = (double) sum / students.size();
        reportArea.setText("Average marks: " + avg);
    }

    private void findHighest() {
        if (students.isEmpty()) {
            reportArea.setText("No students added yet.");
            return;
        }
        Student highest = students.get(0);
        for (Student s : students) {
            if (s.marks > highest.marks) highest = s;
        }
        reportArea.setText("Top student: " + highest.name + " with marks: " + highest.marks);
    }

    private void findLowest() {
        if (students.isEmpty()) {
            reportArea.setText("No students added yet.");
            return;
        }
        Student lowest = students.get(0);
        for (Student s : students) {
            if (s.marks < lowest.marks) lowest = s;
        }
        reportArea.setText("Lowest student: " + lowest.name + " with marks: " + lowest.marks);
    }

    private void displayReport() {
        if (students.isEmpty()) {
            reportArea.setText("No students added yet.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Name\tMarks\n----------------\n");
        for (Student s : students) {
            sb.append(s.name).append("\t").append(s.marks).append("\n");
        }
        // Average, highest, lowest
        int sum = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);
        for (Student s : students) {
            sum += s.marks;
            if (s.marks > highest.marks) highest = s;
            if (s.marks < lowest.marks) lowest = s;
        }
        double avg = (double) sum / students.size();
        sb.append("\nTop student: ").append(highest.name).append(" = ").append(highest.marks);
        sb.append("\nLowest student: ").append(lowest.name).append(" = ").append(lowest.marks);
        sb.append("\nAverage marks: ").append(avg);
        reportArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
