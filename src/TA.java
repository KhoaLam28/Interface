public class TA implements Instructor, Listener{
    private int age;
    private String name;
    public TA(int age, String name){
        this.age = age;
        this.name = name;
    }
    @Override
    public void teach() {
        System.out.println("Teaching");
    }

    @Override
    public void takenotes() {
        System.out.println("Taking notes");
    }
}
