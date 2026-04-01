public class Professor implements Instructor{
    private int age;
    private String name;
    public Professor(int age, String name) {}

    @Override
    public void teach() {
        System.out.println("Teaching");
    }
}
