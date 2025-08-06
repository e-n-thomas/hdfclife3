public abstract class Bird extends Animal{
    public Bird(){}

    public Bird(Animal animal){
    }

    public Bird(String name){
        super(name);
    }

    public void flying(){
        System.out.println(getName()+(" is flying"));
    }

}