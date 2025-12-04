class IceCream {
    void taste() {
        System.out.println("This ice cream tastes sweet 😋");
    }
}

class Vanilla extends IceCream {
    void taste() {
        System.out.println("Vanilla: Soft, creamy & classic 🤍");
    }
}

class Chocolate extends IceCream {
    void taste() {
        System.out.println("Chocolate: Rich, yummy & chocolaty 🤎");
    }
}

public class PolymorphismEx {
    public static void main(String[] args) {
        IceCream ice;

        ice = new Vanilla();
        ice.taste();

        ice = new Chocolate();
        ice.taste();
    }
}
