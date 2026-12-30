public class Student {
    private int age;
    private String name;
    private String secondName;
    private int grade;
    private float GPA;
    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }
    public Student(String name){
        this.name= name;
    }
    public Student(String name, int age){
        this.age=age;
        this.name = name;
    }
}