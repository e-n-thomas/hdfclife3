public class Animal {
    private String name;
    private int age;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public Animal(){}

    public Animal(String name){
        this.name = name;
    }

    public Animal(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void eating(){
        System.out.println(this.name+" is eating");
    }

    public void sleeping(){
        System.out.println(this.name+" is sleeping");
    }

    public void jumping(){
        System.out.println(this.name+" is jumping");
    }
}