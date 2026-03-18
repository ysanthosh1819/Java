class Overloading {

    void add(int a, int b) {
        System.out.println("Addition of a & b: " + (a + b));
    }

    void add(int a, int b, int c) {
        System.out.println("Addition of a, b & c: " + (a + b + c));
    }

    public static void main(String[] args) {
        Overloading obj = new Overloading();
        obj.add(2, 3);
        obj.add(2, 3, 5);
    }
}
