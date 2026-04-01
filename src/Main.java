//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Student student = new Student(19, "Khoa");
        Professor prof = new Professor(36, "Bruce");
        TA ta = new TA(21, "Juan");

        student.takenotes();
        prof.teach();

        ta.takenotes();
        ta.teach();

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        }
    }
