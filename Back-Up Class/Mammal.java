class Mammals{
    void mammal(){
        System.out.println("Inside Mammal class");
    }
}
class Lion extends Mammals{
    void lion(){
        System.out.println("Inside Lion class");
    }
}
class Human extends Mammals{
    void human(){
        System.out.println("Inside Human class");
    }
}
class Main{
    public static void main(String[] args) {
        Lion obj = new Lion();
        obj.roar();
        obj.mam();
    }
}