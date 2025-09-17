package overload;

public class MethondOverloadTest2 {
    public static void main(String[] args) {
        fire();
        fire("A");
        fire("a",2);
    }

    public static void fire(){
        System.out.println("fire");

    }

    public static void fire(String country){
        System.out.println("fire" + country);


    }
    public static void fire(String country, int a){
        System.out.println("fire" + country + a);
    }

}
