package com.goit.module.core.hw5;

import java.util.Objects;

public class StarTrack {
    private Point start;
    private Point finish;

    public Point getStart() {
        return start;
    }

    public void setStart(Point start) {
        this.start = start;
    }

    public Point getFinish() {
        return finish;
    }

    public void setFinish(Point finish) {
        this.finish = finish;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StarTrack track = (StarTrack) o;
        // Objects.equals — безпечно працює з null полями.
        return Objects.equals(start, track.start) &&
                Objects.equals(finish, track.finish);
    }

    @Override
    public int hashCode() {
        // За тими ж полями, що й в equals().
        return Objects.hash(start, finish);
    }
}
