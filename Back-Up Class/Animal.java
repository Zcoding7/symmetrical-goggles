class Animal{
    void eat(){
        System.out.println("eating...Animal class...eat method");
    }
}
class Lion extends Animal{
    void roar(){
        System.out.println("roar...Lion class...roar method");
    }
}
class BabyLion extends Lion{
    void weep(){
        System.out.println("weep...BabyLion class...weep method");
    }
}
class Main{
    public static void main(String[] args) {
        BabyLion obj = new BabyLion();
        obj.eat();
        obj.roar();
        obj.weep();
    }
}