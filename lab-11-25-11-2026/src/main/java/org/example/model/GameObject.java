package org.example.model;

public abstract class GameObject {

    private final Point position;

    protected GameObject(Point position) {
        this.position = position;
    }

    public Point getPosition() {
        return position;
    }

    public boolean occupies(Point point) {
        return position.equals(point);
    }

    public abstract int getPoints();
}
