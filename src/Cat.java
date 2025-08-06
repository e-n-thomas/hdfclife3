public class Cat extends Animal{
    public Cat(){
        super();
    }

    public Cat(String name){
        super(name);
    }

    public Cat(String name, int age){
        super(name,age);
    }

    public void makingNoise(){
        System.out.println(super.getName()+" is meowing");
    }

   @Override
    public void jumping() {
        System.out.println(super.getName()+" is prancing");
    }
}