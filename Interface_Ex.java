interface A{
    void show();
}
interface B{
    void show();
}
class C implements A,B{
    public void show(){
        System.out.println("Same method from both interfaces is implemented here");
    }
}
public class Interface_Ex {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}


