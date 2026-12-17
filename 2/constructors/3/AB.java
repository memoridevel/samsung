class B {
    B() {
        System.out.print("B");
    }

    B(int x) {
        System.out.print("Bi");
    }
}

class A {
    private B b;

    A(B b) {
        this.b = b;
        System.out.print("Ab");
    }

    A() {
        System.out.print("AB");
        this.b = new B();
    }

    A(int x) {
        this.b = new B(x);
        System.out.print("Ai");
    }
}