package com.goit.module.core.hw5;

class Point {
    private int x;
    private int y;
    private int z;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    // Перевизначення методу equals() для порівняння об'єктів Point за значеннями полів x, y та z.
    @Override
    public boolean equals(Object o) {
        // Перевірка на рівність об'єктів за значеннями полів x, y та z.
        if (this == o) return true;
        // Перевірка на null та тип об'єкта.
        if (o == null || getClass() != o.getClass()) return false;
        // Приведення об'єкта до типу Point для порівняння полів.
        Point point = (Point) o;
        // Порівняння значень полів x, y та z.
        return x == point.x && y == point.y && z == point.z;
    }

    // Перевизначення методу hashCode() для забезпечення узгодженості з методом equals().
    @Override
    public int hashCode() {
        // За тими ж полями, що й в equals().
        return java.util.Objects.hash(x, y, z);
    }
}

class PointTest {
    public static void main(String[] args) {
        Point p1 = new Point();
        p1.setX(1);
        p1.setY(1);
        p1.setZ(1);

        Point p2 = new Point();
        p2.setX(1);
        p2.setY(1);
        p2.setZ(1);

        System.out.println(p1.equals(p2));
        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());
    }
}
