public class Student implements Listener{
    @Override
    public void takenotes() {
        System.out.println("Taking notes");
    }

    private int age;
    private String name;
    public Student(int age, String name) {
        this.age = age;
    }
}
