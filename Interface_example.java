interface A {
    void show();
}

interface B {
    void run();
}

class AB implements A, B {

    public void show() {
        System.out.println("Showing...");
    }

    public void run() {
        System.out.println("Running...");
    }
}

public class Interface_example {
    public static void main(String[] args) {

        A aa = new AB();   
        aa.show();         
        
        B bb = new AB();   
        bb.run();          
    }
}
