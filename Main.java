interface Calculator {
    int a = 90;
    int b = 12;

    void add();
    void sub();
    void mul();
    void div();
}


class MaxCal implements Calculator, Execute {
    public void add() {
        System.out.println(a + b);
    }

    public void sub() {
        System.out.println(a - b);
    }

    public void mul() {
        System.out.println(a * b);
    }

    public void div() {
        System.out.println(a / b);
    }

    public void power() {
        System.out.println(Math.pow(a, b));
    }

    public void remainder() {
        System.out.println(a % b);
    }
}

interface Scientific {
    void power();
}

interface Execute extends Scientific {
    public void remainder();
}

enum Status {
    Running, Pending, Failed, Success;
}

enum Laptop {
    MacBook(57766), Ideapad, Rog(786664);

    private int price;

    private Laptop(int price) {
        this.price = price;
    }

    private Laptop() {
        price = 167000;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}

@FunctionalInterface
interface Add {
    int Max(int a, int b);
}

public class Main {
    public static void main(String[] args) {
        Calculator obj;
        obj = new MaxCal();
        obj.add();
        obj.sub();
        obj.mul();
        obj.div();

        Execute obj2 = new MaxCal();
        obj2.power();
        obj2.remainder();

        Status s = Status.Success;
        System.out.println(s);
        System.out.println(s.ordinal());

        Status[] ss = Status.values();
        for (Status st : ss) {
            System.out.println(st + " : " + st.ordinal());
        }

        if (s == Status.Success) {
            System.out.println("Done");
        } else if (s == Status.Failed) {
            System.out.println("Try again");
        } else if (s == Status.Pending) {
            System.out.println("Please wait");
        } else {
            System.out.println("Almost done");
        }

        switch (s) {
            case Success:
                System.out.println("Done");
                break;
            case Failed:
                System.out.println("Try again");
                break;
            case Pending:
                System.out.println("Please wait");
                break;
            default:
                System.out.println("Almost done");
                break;
        }

        Laptop[] lap = Laptop.values();
        for (Laptop la : lap) {
            System.out.println(la + " : " + la.getPrice());
        }

        Add obj4 = (a, b) -> {
            return a + b + 1;
        };

        System.out.println(obj4.Max(10, 20));
    }
}