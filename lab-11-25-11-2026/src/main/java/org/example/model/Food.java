package org.example.model;

public class Food extends GameObject {

    public Food(Point position) {
        super(position);
    }

    @Override
    public int getPoints() {
        return 10;
    }
}
