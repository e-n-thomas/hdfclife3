public class Ostrich extends Bird{
    private Bird bird;
    public Ostrich(String name){
        super(name);
    }

    @Override
    public void flying(){
        System.out.println(getName()+(" cannot fly."));
    }
}