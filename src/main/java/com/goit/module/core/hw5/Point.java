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
        // 1. Это тот же самый объект? Точно равен.
        if (this == o) return true;
        // 2. null никогда не равен объекту.
        if (o == null) return false;
        // 3. Проверяем тип и сразу приводим (pattern matching для instanceof)
        if (!(o instanceof Point other)) return false;
        // 4. Сравниваем поля по значению
        return x == other.x && y == other.y && z == other.z;
    }

    @Override
    public int hashCode() {
        // По тем же полям, что и в equals().
        return Objects.hash(x, y, z);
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
