class Circle {
    int r;

    void area() {
        System.out.println("area=" + (3.14 * r * r));
    }

  public static void main(String[] args) {
        Circle c = new Circle();
        c.r = 14;
        c.area();
    }
}