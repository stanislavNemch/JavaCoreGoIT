package com.goit.module.core.hw5;

import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        // 1. Це той самий об'єкт? Точно рівні.
        if (this == o) return true;
        // 2. null ніколи не дорівнює об'єкту.
        if (o == null) return false;
        // 3. Перевіряємо тип і одразу приводимо (pattern matching для instanceof)
        if (!(o instanceof Point other)) return false;
        // 4. Порівнюємо поля за значенням
        return x == other.x && y == other.y && z == other.z;
    }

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
